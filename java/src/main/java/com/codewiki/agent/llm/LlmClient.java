package com.codewiki.agent.llm;

public interface LlmClient {

    LlmResponse chat(ChatRequest request) throws Exception;
}
