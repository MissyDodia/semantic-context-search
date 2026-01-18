package com.example.semantics.Context.Search.controller;

import com.example.semantics.Context.Search.dto.AddContextRequest;
import com.example.semantics.Context.Search.dto.SearchRequest;
import com.example.semantics.Context.Search.dto.SearchResult;
import com.example.semantics.Context.Search.service.ContextSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/context")
@RequiredArgsConstructor
public class ContextSearchController {
    
    private final ContextSearchService contextSearchService;
    
    @PostMapping("/add")
    public ResponseEntity<Map<String, String>> addContext(@RequestBody AddContextRequest request) {
        String id = contextSearchService.addContext(request.getContent());
        return ResponseEntity.ok(Map.of("id", id, "message", "Context added successfully"));
    }
    
    @PostMapping("/search")
    public ResponseEntity<List<SearchResult>> searchContext(@RequestBody SearchRequest request) {
        List<SearchResult> results = contextSearchService.searchSimilar(
            request.getQuery(), 
            request.getTopK(), 
            request.getThreshold()
        );
        return ResponseEntity.ok(results);
    }
}