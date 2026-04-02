package com.codewiki.agent.llm;

public class LlmResponse {

    private final String content;
    private final String model;

    public LlmResponse(String content, String model) {
        this.content = content;
        this.model = model;
    }

    public String getContent() {
        return content;
    }

    public String getModel() {
        return model;
    }
}
