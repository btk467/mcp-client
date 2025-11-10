package dev.vms.wcb.mcpclient;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.template.st.StTemplateRenderer;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pinecone.PineconeVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
	
	@Bean
	QuestionAnswerAdvisor questionAnswerAdvisor(VectorStore vectorStore) {
		
//		PromptTemplate customPromptTemplate = PromptTemplate.builder()
//			    .renderer(StTemplateRenderer.builder().startDelimiterToken('<').endDelimiterToken('>').build())
//			    .template("""
//			            <query>
//
//			            Context information is below.
//
//						---------------------
//						<question_answer_context>
//						---------------------
//
//						Given the context information and no prior knowledge, answer the query.
//
//						Follow these rules:
//
//						1. If the answer is not in the context, just say that you don't know.
//						2. Avoid statements like "Based on the context..." or "The provided information...".
//			            """)
//			    .build();		
//		
		return QuestionAnswerAdvisor.builder(vectorStore)
//				.promptTemplate(customPromptTemplate)
				.build();
	}
	
	@Bean
	VectorStore pineconeVectorStore(EmbeddingModel embeddingModel,
			@Value("${etl.pinecone.api-key}") String pineconeApiKey,
			@Value("${etl.pinecone.index-name}") String pineconeIndexName			
			) {
	    return PineconeVectorStore.builder(embeddingModel)
	            .apiKey(pineconeApiKey)
	            .indexName(pineconeIndexName)
//	            .namespace(PINECONE_NAMESPACE) // the free tier doesn't support namespaces.
//	            .contentFieldName(CUSTOM_CONTENT_FIELD_NAME) // optional field to store the original content. Defaults to `document_content`
	            .build();
	}
	
	
	@Bean
	RetrievalAugmentationAdvisor retrievalAugmentationAdvisor(VectorStore vectorStore, ChatClient.Builder chatClientBuilder) {
	    // This advisor retrieves context from the vector store and adds it to the prompt
        return RetrievalAugmentationAdvisor.builder()
                .queryTransformers(RewriteQueryTransformer.builder()
                        .chatClientBuilder(chatClientBuilder.build().mutate())
                        .build())
                .documentRetriever(VectorStoreDocumentRetriever.builder()
                        .similarityThreshold(0.50)
                        .vectorStore(vectorStore)
                        .build())
                .build();
		
//		  // 2. Create a VectorStoreDocumentRetriever
//        VectorStoreDocumentRetriever documentRetriever = VectorStoreDocumentRetriever.builder()
//                .vectorStore(vectorStore)
//                .similarityThreshold(0.7) // Adjust as needed
//                .build();

        
        
        // 3. Create the RetrievalAugmentationAdvisor
//        return RetrievalAugmentationAdvisor.builder()
//                .documentRetriever(documentRetriever)
//                .build();
	}	
}
