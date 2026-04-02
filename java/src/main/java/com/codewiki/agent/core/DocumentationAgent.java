package com.codewiki.agent.core;

import com.codewiki.agent.model.AgentContext;

public interface DocumentationAgent {

    AgentResult run(String userPrompt, AgentContext context) throws Exception;
}
