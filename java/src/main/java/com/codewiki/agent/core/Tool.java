package com.codewiki.agent.core;

import com.codewiki.agent.model.AgentContext;

import java.util.Map;

public interface Tool {

    String name();

    String description();

    ToolResult execute(Map<String, Object> args, AgentContext context) throws Exception;
}
