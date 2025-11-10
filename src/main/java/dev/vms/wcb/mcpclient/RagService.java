package dev.vms.wcb.mcpclient;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage; // Changed import
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;

@Service
@Slf4j
public class RagService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/prompts/rag-prompt.st")
    private Resource ragPromptTemplate;

    public RagService(ChatClient.Builder chatClientBuilder, VectorStore vectorStore, ToolCallbackProvider tools) {
        this.chatClient = chatClientBuilder
//        		.defaultToolCallbacks(tools)
                .build();
        this.vectorStore = vectorStore;
    }

    public Flux<String> retrieveAndGenerate(String message) {
        List<Document> similarDocuments = vectorStore
                .similaritySearch(SearchRequest
                        .builder()
                        .query(message)
                        .topK(1)
                        .build());
        log.debug(">>> Similar documents: {}", similarDocuments);

        String information = similarDocuments.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n"));
        log.debug(">>> Information: {}", information);

        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate(ragPromptTemplate);
        Prompt prompt = new Prompt(List.of(
                systemPromptTemplate.createMessage(
                        Map.of("information", information)),
                new UserMessage(message)));

        log.debug(">>> Prompt: {}", prompt.getContents());
        log.debug(">>> Query: {}", message);
        
        return chatClient
        		.prompt(prompt)
        		.user(message)
        		.stream()
        		.content(); 
    }
}