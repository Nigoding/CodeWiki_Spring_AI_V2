package com.codewiki.agent.orchestrator;

import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;
import com.codewiki.agent.service.DocumentationCommandService;
import com.codewiki.agent.tool.ModuleProcessor;
import org.springframework.stereotype.Component;

@Component
public class ModuleProcessorBridge implements ModuleProcessor {

    private final DocumentationCommandService documentationCommandService;

    public ModuleProcessorBridge(DocumentationCommandService documentationCommandService) {
        this.documentationCommandService = documentationCommandService;
    }

    @Override
    public ModuleTree process(ModuleTask task) throws Exception {
        return documentationCommandService.generateModule(task);
    }
}
