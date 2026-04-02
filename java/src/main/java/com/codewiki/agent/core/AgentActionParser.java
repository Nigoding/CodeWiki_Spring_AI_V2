package com.codewiki.agent.core;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

public class AgentActionParser {

    private final ObjectMapper objectMapper;

    public AgentActionParser() {
        this.objectMapper = new ObjectMapper();
    }

    public AgentAction parse(String content) throws IOException {
        Map<String, Object> payload = objectMapper.readValue(content, new TypeReference<Map<String, Object>>() { });
        String type = stringValue(payload.get("type"));
        if ("final".equals(type)) {
            return AgentAction.finalAnswer(stringValue(payload.get("content")));
        }
        if ("tool_call".equals(type)) {
            @SuppressWarnings("unchecked")
            Map<String, Object> args = (Map<String, Object>) payload.get("args");
            return AgentAction.toolCall(stringValue(payload.get("tool")), args);
        }
        throw new IOException("Unsupported agent action type: " + type);
    }

    private String stringValue(Object value) {
        return value == null ? null : String.valueOf(value);
    }
}
