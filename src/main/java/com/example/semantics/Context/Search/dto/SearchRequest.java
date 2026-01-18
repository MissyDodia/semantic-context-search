package com.example.semantics.Context.Search.dto;

import lombok.Data;

@Data
public class SearchRequest {
    private String query;
    private int topK = 5;
    private double threshold = 0.7;
}