package com.codewiki.agent.service;

import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;

@Component
public class AgentContextFactory {

    public AgentContext create(ModuleTask task, ModuleTree moduleTree) {
        AgentContext context = new AgentContext();
        context.setAbsoluteDocsPath(task.getWorkingDir());
        context.setAbsoluteRepoPath(task.getRepoPath());
        context.setRegistry(new LinkedHashMap<String, Object>());
        context.setComponents(task.getComponents());
        context.setPathToCurrentModule(task.getModulePath());
        context.setCurrentModuleName(task.getModuleName());
        context.setModuleTree(moduleTree);
        context.setMaxDepth(task.getMaxDepth());
        context.setCurrentDepth(task.getCurrentDepth() <= 0 ? 1 : task.getCurrentDepth());
        context.setCustomInstructions(task.getCustomInstructions());
        return context;
    }
}
