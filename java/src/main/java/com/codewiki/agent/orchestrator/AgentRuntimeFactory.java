package com.codewiki.agent.orchestrator;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class AgentRuntimeFactory {

    private final ApplicationContext applicationContext;

    public AgentRuntimeFactory(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    public AgentOrchestrator getAgentOrchestrator() {
        return applicationContext.getBean(AgentOrchestrator.class);
    }
}
