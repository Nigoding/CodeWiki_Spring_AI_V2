package com.codewiki.agent.service;

import com.codewiki.agent.core.AgentResult;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.repository.DocRepository;
import com.codewiki.agent.repository.ModuleTreeRepository;
import org.springframework.stereotype.Service;

@Service
public class DocumentationPersistenceService {

    private final DocRepository docRepository;
    private final ModuleTreeRepository moduleTreeRepository;

    public DocumentationPersistenceService(DocRepository docRepository, ModuleTreeRepository moduleTreeRepository) {
        this.docRepository = docRepository;
        this.moduleTreeRepository = moduleTreeRepository;
    }

    public void save(ModuleTask task, AgentContext context, AgentResult result) throws Exception {
        if (result.getFinalContent() != null && !result.getFinalContent().trim().isEmpty()
                && !docRepository.moduleDocExists(task.getWorkingDir(), task.getModuleName())) {
            docRepository.writeModuleDoc(task.getWorkingDir(), task.getModuleName(), result.getFinalContent());
            context.getModuleTree().put(task.getModuleName(), "generated");
        }
        moduleTreeRepository.save(context.getModuleTree(), task.getWorkingDir());
    }
}
