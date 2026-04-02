package com.codewiki.agent.llm;

import com.codewiki.agent.core.Message;

import java.util.List;

public class ChatRequest {

    private final List<Message> messages;
    private final List<ToolDefinition> tools;

    public ChatRequest(List<Message> messages, List<ToolDefinition> tools) {
        this.messages = messages;
        this.tools = tools;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public List<ToolDefinition> getTools() {
        return tools;
    }
}
