package com.codewiki.agent.application;

import com.codewiki.agent.agent.ModuleDocumentationAgent;
import com.codewiki.agent.core.AgentResult;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;
import com.codewiki.agent.orchestrator.AgentSelector;
import com.codewiki.agent.repository.DocRepository;
import com.codewiki.agent.repository.ModuleTreeRepository;
import com.codewiki.agent.service.AgentContextFactory;
import com.codewiki.agent.service.DocumentationGuard;
import com.codewiki.agent.service.DocumentationPersistenceService;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class ModuleDocumentationOrchestrator {

    private static final Logger LOGGER = Logger.getLogger(ModuleDocumentationOrchestrator.class.getName());

    private final ModuleTreeRepository moduleTreeRepository;
    private final DocRepository docRepository;
    private final DocumentationGuard documentationGuard;
    private final AgentContextFactory agentContextFactory;
    private final AgentSelector agentSelector;
    private final DocumentationPersistenceService persistenceService;

    public ModuleDocumentationOrchestrator(ModuleTreeRepository moduleTreeRepository,
                                           DocRepository docRepository,
                                           DocumentationGuard documentationGuard,
                                           AgentContextFactory agentContextFactory,
                                           AgentSelector agentSelector,
                                           DocumentationPersistenceService persistenceService) {
        this.moduleTreeRepository = moduleTreeRepository;
        this.docRepository = docRepository;
        this.documentationGuard = documentationGuard;
        this.agentContextFactory = agentContextFactory;
        this.agentSelector = agentSelector;
        this.persistenceService = persistenceService;
    }

    public ModuleTree process(ModuleTask task) throws Exception {
        LOGGER.info("Processing module: " + task.getModuleName());

        ModuleTree moduleTree = moduleTreeRepository.load(task.getWorkingDir());
        boolean overviewExists = docRepository.overviewExists(task.getWorkingDir());
        boolean moduleDocExists = docRepository.moduleDocExists(task.getWorkingDir(), task.getModuleName());
        if (documentationGuard.shouldSkip(task, overviewExists, moduleDocExists)) {
            LOGGER.info("Skipping module due to existing documentation: " + task.getModuleName());
            return moduleTree;
        }

        AgentContext context = agentContextFactory.create(task, moduleTree);
        ModuleDocumentationAgent agent = agentSelector.select(task);
        AgentResult result = agent.run(task, context);
        persistenceService.save(task, context, result);
        LOGGER.info("Finished module: " + task.getModuleName() + ", agent=" + agent.getAgentName() + ", steps=" + result.getSteps());
        return context.getModuleTree();
    }
}
