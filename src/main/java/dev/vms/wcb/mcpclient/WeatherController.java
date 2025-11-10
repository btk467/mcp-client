package dev.vms.wcb.mcpclient;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;

//@RestController
@Slf4j
public class WeatherController {

	private final ChatClient chatClient;
	private final VectorStore vectorStore;	
	private final Advisor retrievalAugmentationAdvisor;
	private final ToolCallbackProvider tools;

	public WeatherController(
			ChatClient.Builder builder, 
			ToolCallbackProvider tools,
			QuestionAnswerAdvisor questionAnswerAdvisor,
			Advisor retrievalAugmentationAdvisor, 
			VectorStore vectorStore) {

		chatClient = builder
			.defaultAdvisors(questionAnswerAdvisor, retrievalAugmentationAdvisor)
//			.defaultToolCallbacks(tools)
			.build();

		this.vectorStore = vectorStore;
		this.retrievalAugmentationAdvisor = retrievalAugmentationAdvisor;
		this.tools = tools;
		log.info("Chat service created");
	}

	@GetMapping("/api/chat")
	public Flux<String> chat(@RequestParam String message) {

		
		

//        List<Document> relevantDocuments = vectorStore.similaritySearch(message);
//
//        // 2. Construct a prompt that includes the retrieved content
//        StringBuilder promptBuilder = new StringBuilder();
//        promptBuilder.append("Based on the following information:\n\n");
//        for (Document doc : relevantDocuments) {
//            promptBuilder.append(doc.getFormattedContent()).append("\n\n");
//        }
//        promptBuilder.append("Answer the following question: ").append(message);
//

		var result = chatClient
//				.prompt("As an agent provide the honest answer to user question.")
				.prompt()
//				.advisors(retrievalAugmentationAdvisor)
//				.advisors(questionAnswerAdvisor, retrievalAugmentationAdvisor)
//				.defaultToolCallbacks(tools)
				.user(message)
				.stream()
				.content();
		
		return result; 
	}
	
	@GetMapping("/api/vectors")
	public ResponseEntity<?> createIndex() {
		// ...

		List <Document> documents = List.of(
		    new Document("Spring AI rocks!! Spring AI rocks!! Spring AI rocks!! Spring AI rocks!! Spring AI rocks!!", Map.of("meta1", "meta1")),
		    new Document("The World is Big and Salvation Lurks Around the Corner"),
		    new Document("You walk forward facing the past and you turn back toward the future.", Map.of("meta2", "meta2")));

		// Add the documents
		vectorStore.add(documents);

		return ResponseEntity.ok().build();
	}
}
