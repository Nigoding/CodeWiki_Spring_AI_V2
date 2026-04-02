package com.codewiki.agent.core;

import java.util.Collections;
import java.util.Map;

public class AgentAction {

    private final String type;
    private final String content;
    private final String tool;
    private final Map<String, Object> args;

    public AgentAction(String type, String content, String tool, Map<String, Object> args) {
        this.type = type;
        this.content = content;
        this.tool = tool;
        this.args = args == null ? Collections.<String, Object>emptyMap() : args;
    }

    public static AgentAction finalAnswer(String content) {
        return new AgentAction("final", content, null, Collections.<String, Object>emptyMap());
    }

    public static AgentAction toolCall(String tool, Map<String, Object> args) {
        return new AgentAction("tool_call", null, tool, args);
    }

    public String getType() {
        return type;
    }

    public String getContent() {
        return content;
    }

    public String getTool() {
        return tool;
    }

    public Map<String, Object> getArgs() {
        return args;
    }
}
