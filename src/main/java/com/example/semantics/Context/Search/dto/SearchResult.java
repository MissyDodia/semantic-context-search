package com.example.semantics.Context.Search.dto;

import lombok.Data;

@Data
public class SearchResult {
    private String id;
    private String content;

    public SearchResult(String id, String content) {
        this.id = id;
        this.content = content;
    }
}