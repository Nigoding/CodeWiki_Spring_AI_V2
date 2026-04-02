package com.codewiki.agent.orchestrator;

import com.codewiki.agent.agent.ModuleDocumentationAgent;
import com.codewiki.agent.model.ModuleTask;
import org.springframework.stereotype.Component;

@Component
public class AgentFactory {

    private final AgentSelector agentSelector;

    public AgentFactory(AgentSelector agentSelector) {
        this.agentSelector = agentSelector;
    }

    public ModuleDocumentationAgent create(ModuleTask task) {
        return agentSelector.select(task);
    }
}
