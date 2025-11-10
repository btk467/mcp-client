package dev.vms.wcb.mcpclient;

//@Service
//@Slf4j
public class PineconeEmbeddedVectorStore {//extends AbstractObservationVectorStore {

//	private static final int DEFAULT_TOP_K = 5;
//	private static final String DEFAULT_NAMESPACE = "__default__";
//	private static final List<String> DEFAULT_FIELDS_RESPONSE = List.of("text", "category");
//
//	private Index index;
//
//	public PineconeEmbeddedVectorStore(AbstractVectorStoreBuilder<?> builder,
//			@Value("${etl.pinecone.api-key}") String pineconeApiKey,
//			@Value("${etl.pinecone.index-name}") String pineconeIndexName) {
//
//		super(builder);
//		Pinecone pc = new Pinecone.Builder(pineconeApiKey).build();
//		index = pc.getIndexConnection(pineconeIndexName);
//	}
//
//	@Override
//	public void doAdd(List<Document> documents) {
//        try {
//            log.debug("Preparing {} documents to upsert into pinecone ..." + documents.size());
//    		List<Map<String, String>> upsertRecords = new ArrayList<>();
//    		for (Document document : documents) {
//    			HashMap<String, String> record = new HashMap<>();
//    			record.put("_id", document.getId());
//    			record.put("source_uri", (String) document.getMetadata().get("source_uri"));
//    			record.put("file_name", (String) document.getMetadata().get("file_name"));
//    			record.put("text", document.getText());
//    			upsertRecords.add(record);
//    		}
//            log.debug("Upserting {} records ..." + upsertRecords.size());
//            index.upsertRecords(DEFAULT_NAMESPACE, upsertRecords);
//            log.debug("Upserting done.");
//          } catch (Exception e) {
//            log.error("Pinecone Client API failed: " + e);
//			throw new IllegalStateException("Failed to upsert document to Pinecone", e);
//          }
//	}
//
//	@Override
//	public void doDelete(List<String> idList) {
//		try {
//			index.deleteByIds(idList);
//		} catch (Exception e) {
//            log.error("Delete documents by ids failed. ids: {}", String.join(" ,",idList));
//			throw new IllegalStateException("Failed to delete vectors from Pinecone", e);
//		}
//	}
//
//	@Override
//	public List<Document> doSimilaritySearch(SearchRequest request) {
//		try {
//			log.debug("RAG: Searching ebbedings for query: {}", request.getQuery());
//			SearchRecordsResponse matches = index.searchRecordsByText(request.getQuery(), DEFAULT_NAMESPACE,
//					DEFAULT_FIELDS_RESPONSE, DEFAULT_TOP_K, null, null);
//
//			List<Document> docs = new ArrayList<>();
//			for (var match : matches.getResult().getHits()) {
//				docs.add(Document.builder().id(match.getId()).text(match.getFields().toString())
//						.score(match.getScore().doubleValue()).metadata(match.getAdditionalProperties()).build());
//			}
//			return docs;
//		} catch (Exception e) {
//			throw new IllegalStateException("Failed to query Pinecone", e);
//		}
//	}
//
//	@Override
//	public org.springframework.ai.vectorstore.observation.VectorStoreObservationContext.Builder createObservationContextBuilder(
//			String operationName) {
//		return VectorStoreObservationContext.builder(this.getClass().getSimpleName(), operationName);
//	}
}
