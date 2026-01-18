package com.example.semantics.Context.Search.service;

import com.example.semantics.Context.Search.dto.SearchResult;
import com.example.semantics.Context.Search.model.ContextDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContextSearchService {
    
    private final VectorStore vectorStore; //spring ai interface
   // private final EmbeddingModel embeddingModel;
    private final MongoTemplate mongoTemplate;
    
    public String addContext(String content) {
        ContextDocument contextDoc = new ContextDocument(content);
        ContextDocument saved = mongoTemplate.save(contextDoc);
        
        Document document = new Document(content);//convert regular text to AI prosessable formate
        document.getMetadata().put("id", saved.getId());
        
        vectorStore.add(List.of(document));
        
        return saved.getId();
    }
    
    public List<SearchResult> searchSimilar(String query, int topK, double threshold) {
        SearchRequest searchRequest = SearchRequest.query(query)
                .withTopK(topK)
                .withSimilarityThreshold(threshold);
                
        List<Document> results = vectorStore.similaritySearch(searchRequest);//embedded new title and find similar
        
        return results.stream()
                .map(doc -> new SearchResult(
                    (String) doc.getMetadata().get("id"),
                    doc.getContent()
                ))
                .collect(Collectors.toList());
    }
}