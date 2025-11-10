package dev.vms.wcb.mcpclient;

//@Slf4j
public class PineconeEmbeddedModel {//extends AbstractEmbeddingModel {
//
//	private static final String REQUEST_INSTRUCTIONS_CANNOT_BE_NULL_OR_EMPTY = "Request:instructions cannot be null or empty.";
//	private static final int DEFAULT_TOP_K = 5;
//	private static final String DEFAULT_NAMESPACE = "__default__";
////	private static final String DEFAULT_EMBEDDING_MODEL = "multilingual-e5-large";
//	private static final Map<String, Object> EMBEDDING_MODEL_PARAMETERS = Map.of("input_type", "passage", "truncate","END");
//	private static final List<String> DEFAULT_FIELDS_RESPONSE = List.of("chunk_text");
//
//
////	private String embeddingModel = null;
//	private Map<String, Object> modelParameters = null;
////	private Inference inference = null;
////	private Pinecone client = null;
//	private Index index = null;
//
//	protected PineconeEmbeddedModel(String pineconeApiKey, String pineconeIndexName, Map<String, Object> modelParameters) {
//
//		//this.embeddingModel = embeddingModel;
//		this.modelParameters = modelParameters;
//
//		Pinecone pc = new Pinecone.Builder(pineconeApiKey).build();
//		index = pc.getIndexConnection(pineconeIndexName);
//	}
//
//	public PineconeEmbeddedModel(String pineconeApiKey, String index) {
//		this(pineconeApiKey, index, EMBEDDING_MODEL_PARAMETERS);
//	}
//
//	@Override
//	public EmbeddingResponse call(EmbeddingRequest request) {
//		Assert.notEmpty(request.getInstructions(), REQUEST_INSTRUCTIONS_CANNOT_BE_NULL_OR_EMPTY);
//		try {
//			String query = String.join("\n", request.getInstructions());
//			log.debug("Call to search embeddings for query: {}", query);
//			SearchRecordsResponse matches = index.searchRecordsByText(
//					query, 
//					DEFAULT_NAMESPACE,
//					DEFAULT_FIELDS_RESPONSE, 
//					DEFAULT_TOP_K, 
//					null, null);
//
//			List<Embedding> embeddings = new ArrayList<>();
//			for (var match : matches.getResult().getHits()) {
//				embeddings.add(
//						new Embedding() .builder()
//						.id(match.getId())
//						.text(match.getFields().toString())
//						.score(match.getScore().doubleValue())
//						.metadata(match.getAdditionalProperties())
//						.build());
//			}
//			return docs;
//		} catch (Exception e) {
//			throw new IllegalStateException("Failed to query Pinecone", e);
//		}
//		
//		
//		
//		
//		
//		List<Embedding> springEmbeddings = null;
//
//		
//		try {
//			// Search the dense index
//			SearchRecordsResponse recordsResponse = index
//					.searchRecordsByText(String.join("\n", request.getInstructions()), DEFAULT_NAMESPACE, DEFAULT_FIELDS_RESPONSE, DEFAULT_TOP_K, null, null);
//			
//			// Log the results
//			log.debug("Index Search result: {}", recordsResponse.toString());
//			
//			//convert response to EmbeddingResponse
//			
//			
//		} catch (org.openapitools.db_data.client.ApiException e) {
//			log.error("Pinecone Client API failed: " + e);
//			throw new RuntimeException(e);
//		}
//
//
////		
////		
////		try {
////
////			client.get
////			List<org.openapitools.inference.client.model.Embedding> pcEmbeddings = 
////		            inference.embed(embeddingModel, modelParameters, inputs).getData();
////		    
////		    // Transform to org.springframework.ai.embedding.Embedding list
////		    springEmbeddings = IntStream.range(0, pcEmbeddings.size())
////		            .mapToObj(index -> {
////		                List<Float> floatList = pcEmbeddings.get(index).getDenseEmbedding().getValues();
////		                
////		                // Convert List<Float> to float[]
////		                float[] values = new float[floatList.size()];
////		                for (int i = 0; i < floatList.size(); i++) {
////		                    values[i] = floatList.get(i);
////		                }
////		                
////		                return new org.springframework.ai.embedding.Embedding(values, index);
////		            })
////		            .collect(Collectors.toList());
////		    
////		} catch (ApiException e) {
////		    log.error("Pinecone Client API failed: " + e);
////		    throw new RuntimeException(e);
////		}
//
//		return new EmbeddingResponse(springEmbeddings);
//	}
//
//	@Override
//	public float[] embed(Document document) {
//		// Extract text from the document
//		String text = document.getText();
//
//		// Create input list with single document text
//		List<String> inputs = Collections.singletonList(text);
//
//		try {
//
//			// Get embedding from Pinecone
//			List<org.openapitools.inference.client.model.Embedding> pcEmbeddings = inference
//					.embed(embeddingModel, modelParameters, inputs).getData();
//
//			// Should only have one embedding for one input
//			if (pcEmbeddings.isEmpty()) {
//				throw new RuntimeException("No embedding returned from Pinecone");
//			}
//
//			List<Float> floatList = pcEmbeddings.get(0).getDenseEmbedding().getValues();
//
//			// Convert List<Float> to float[]
//			float[] values = new float[floatList.size()];
//			for (int i = 0; i < floatList.size(); i++) {
//				values[i] = floatList.get(i);
//			}
//
//			return values;
//
//		} catch (ApiException e) {
//			log.error("Pinecone Client API failed: " + e);
//			throw new RuntimeException(e);
//		}
//	}
}

//
//@Override
//public EmbeddingResponse call(EmbeddingRequest request) {
//	Assert.notEmpty(request.getInstructions(), "At least one text item is required!");
//}	
//
//public float[] embed(Document document) {
//
//	float[] result = null;
//	try {
//
//		inference.embed(embeddingModel, modelParameters, parameters);
//	    
//	    // Transform to org.springframework.ai.embedding.Embedding list
//	    springEmbeddings = IntStream.range(0, pcEmbeddings.size())
//	            .mapToObj(index -> {
//	                List<Float> floatList = pcEmbeddings.get(index).getDenseEmbedding().getValues();
//	                
//	                // Convert List<Float> to float[]
//	                float[] values = new float[floatList.size()];
//	                for (int i = 0; i < floatList.size(); i++) {
//	                    values[i] = floatList.get(i);
//	                }
//	                
//	                return new org.springframework.ai.embedding.Embedding(values, index);
//	            })
//	            .collect(Collectors.toList());
//	    
//	} catch (ApiException e) {
//	    log.error("Pinecone Client API failed: " + e);
//	    throw new RuntimeException(e);
//	}
//
//	
//	
//	// Generate embeddings for the input data
//	EmbeddingsList embeddings = inference.embed(embeddingModel, parameters, inputs);
//	return null;
//}
//
//}
