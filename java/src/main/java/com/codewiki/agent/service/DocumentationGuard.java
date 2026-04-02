package com.codewiki.agent.service;

import com.codewiki.agent.config.AgentProperties;
import com.codewiki.agent.model.ModuleTask;
import org.springframework.stereotype.Component;

@Component
public class DocumentationGuard {

    private final AgentProperties agentProperties;

    public DocumentationGuard(AgentProperties agentProperties) {
        this.agentProperties = agentProperties;
    }

    public boolean shouldSkip(ModuleTask task, boolean overviewExists, boolean moduleDocExists) {
        if (agentProperties.isForceRegenerate()) {
            return false;
        }
        return overviewExists || moduleDocExists;
    }
}
