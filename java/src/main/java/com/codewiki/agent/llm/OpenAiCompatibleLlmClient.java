package com.codewiki.agent.llm;

import com.codewiki.agent.config.LlmProperties;
import com.codewiki.agent.core.Message;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class OpenAiCompatibleLlmClient implements LlmClient {

    private final RestTemplate restTemplate;
    private final LlmProperties llmProperties;
    private final ObjectMapper objectMapper;

    public OpenAiCompatibleLlmClient(RestTemplate restTemplate, LlmProperties llmProperties, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.llmProperties = llmProperties;
        this.objectMapper = objectMapper;
    }

    @Override
    public LlmResponse chat(ChatRequest request) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (llmProperties.getApiKey() != null && !llmProperties.getApiKey().trim().isEmpty()) {
            headers.setBearerAuth(llmProperties.getApiKey());
        }

        Map<String, Object> payload = new LinkedHashMap<String, Object>();
        payload.put("model", llmProperties.getModel());
        payload.put("messages", toMessagePayloads(request.getMessages()));
        payload.put("temperature", 0.2d);
        payload.put("metadata", toolMetadata(request.getTools()));

        HttpEntity<Map<String, Object>> entity = new HttpEntity<Map<String, Object>>(payload, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(llmProperties.getEndpoint(), entity, String.class);
        Map<String, Object> responseBody = objectMapper.readValue(response.getBody(), new TypeReference<Map<String, Object>>() { });
        return new LlmResponse(readAssistantContent(responseBody), llmProperties.getModel());
    }

    private List<Map<String, Object>> toMessagePayloads(List<Message> messages) {
        List<Map<String, Object>> payloads = new ArrayList<Map<String, Object>>();
        for (Message message : messages) {
            Map<String, Object> payload = new LinkedHashMap<String, Object>();
            payload.put("role", message.getRole());
            payload.put("content", message.getContent());
            if (message.getName() != null) {
                payload.put("name", message.getName());
            }
            payloads.add(payload);
        }
        return payloads;
    }

    private List<Map<String, String>> toolMetadata(List<ToolDefinition> tools) {
        List<Map<String, String>> metadata = new ArrayList<Map<String, String>>();
        for (ToolDefinition tool : tools) {
            Map<String, String> value = new LinkedHashMap<String, String>();
            value.put("name", tool.getName());
            value.put("description", tool.getDescription());
            metadata.add(value);
        }
        return metadata;
    }

    @SuppressWarnings("unchecked")
    private String readAssistantContent(Map<String, Object> response) {
        Object choicesValue = response.get("choices");
        if (!(choicesValue instanceof List)) {
            throw new IllegalStateException("Missing choices field in LLM response");
        }

        List<Object> choices = (List<Object>) choicesValue;
        if (choices.isEmpty()) {
            throw new IllegalStateException("Empty choices field in LLM response");
        }

        Map<String, Object> choice = (Map<String, Object>) choices.get(0);
        Map<String, Object> message = (Map<String, Object>) choice.get("message");
        if (message == null || message.get("content") == null) {
            throw new IllegalStateException("Missing assistant content in LLM response");
        }

        return String.valueOf(message.get("content"));
    }
}
