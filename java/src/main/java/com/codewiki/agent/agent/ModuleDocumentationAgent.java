package com.codewiki.agent.agent;

import com.codewiki.agent.core.AgentResult;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.model.ModuleTask;

public interface ModuleDocumentationAgent {

    boolean supports(ModuleTask task);

    AgentResult run(ModuleTask task, AgentContext context) throws Exception;

    String getAgentName();
}
