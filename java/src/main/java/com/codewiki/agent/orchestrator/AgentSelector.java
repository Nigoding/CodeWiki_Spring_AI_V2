package com.codewiki.agent.orchestrator;

import com.codewiki.agent.agent.ModuleDocumentationAgent;
import com.codewiki.agent.model.ModuleTask;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AgentSelector {

    private final List<ModuleDocumentationAgent> agents;

    public AgentSelector(List<ModuleDocumentationAgent> agents) {
        this.agents = agents;
    }

    public ModuleDocumentationAgent select(ModuleTask task) {
        for (ModuleDocumentationAgent agent : agents) {
            if (agent.supports(task)) {
                return agent;
            }
        }
        throw new IllegalStateException("No suitable module documentation agent found for module: " + task.getModuleName());
    }
}
