package com.codewiki.agent.application;

import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;
import com.codewiki.agent.service.DocumentationCommandService;
import org.springframework.stereotype.Service;

@Service
public class DocumentationApplicationService implements DocumentationCommandService {

    private final ModuleDocumentationOrchestrator moduleDocumentationOrchestrator;

    public DocumentationApplicationService(ModuleDocumentationOrchestrator moduleDocumentationOrchestrator) {
        this.moduleDocumentationOrchestrator = moduleDocumentationOrchestrator;
    }

    @Override
    public ModuleTree generateModule(ModuleTask task) throws Exception {
        return moduleDocumentationOrchestrator.process(task);
    }
}
