package com.codewiki.agent.core;

public class ToolResult {

    private final boolean success;
    private final String content;

    public ToolResult(boolean success, String content) {
        this.success = success;
        this.content = content;
    }

    public static ToolResult success(String content) {
        return new ToolResult(true, content);
    }

    public static ToolResult failure(String content) {
        return new ToolResult(false, content);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getContent() {
        return content;
    }

    public String toPromptText() {
        return "{\"success\":" + success + ",\"content\":" + AgentStrings.quoteJson(content) + "}";
    }
}
