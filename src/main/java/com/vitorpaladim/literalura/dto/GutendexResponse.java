package com.vitorpaladim.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexResponse {
    
    @JsonProperty("count")
    private int count;
    
    @JsonProperty("results")
    private List<LivroDTO> results;
    
    public int getCount() {
        return count;
    }
    
    public void setCount(int count) {
        this.count = count;
    }
    
    public List<LivroDTO> getResults() {
        return results;
    }
    
    public void setResults(List<LivroDTO> results) {
        this.results = results;
    }
}
