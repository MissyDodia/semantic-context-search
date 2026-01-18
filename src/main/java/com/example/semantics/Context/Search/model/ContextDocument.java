package com.example.semantics.Context.Search.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "context_documents")
public class ContextDocument {
    @Id
    private String id;
    private String content;
    private LocalDateTime createdAt;
    
    public ContextDocument() {
        this.createdAt = LocalDateTime.now();
    }
    
    public ContextDocument(String content) {
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }
}