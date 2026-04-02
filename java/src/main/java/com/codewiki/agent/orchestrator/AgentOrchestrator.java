package com.codewiki.agent.orchestrator;

import com.codewiki.agent.application.ModuleDocumentationOrchestrator;
import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;
import org.springframework.stereotype.Service;

@Service
public class AgentOrchestrator {

    private final ModuleDocumentationOrchestrator moduleDocumentationOrchestrator;

    public AgentOrchestrator(ModuleDocumentationOrchestrator moduleDocumentationOrchestrator) {
        this.moduleDocumentationOrchestrator = moduleDocumentationOrchestrator;
    }

    public ModuleTree processModule(ModuleTask task) throws Exception {
        return moduleDocumentationOrchestrator.process(task);
    }
}
