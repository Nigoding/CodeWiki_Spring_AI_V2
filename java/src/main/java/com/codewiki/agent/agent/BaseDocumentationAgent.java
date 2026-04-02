package com.codewiki.agent.agent;

import com.codewiki.agent.config.AgentProperties;
import com.codewiki.agent.core.AgentExecutor;
import com.codewiki.agent.core.AgentResult;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.prompt.PromptTemplateService;

import java.util.List;

public abstract class BaseDocumentationAgent implements ModuleDocumentationAgent {

    private final AgentExecutor agentExecutor;
    private final PromptTemplateService promptTemplateService;
    private final AgentProperties agentProperties;

    protected BaseDocumentationAgent(AgentExecutor agentExecutor,
                                     PromptTemplateService promptTemplateService,
                                     AgentProperties agentProperties) {
        this.agentExecutor = agentExecutor;
        this.promptTemplateService = promptTemplateService;
        this.agentProperties = agentProperties;
    }

    @Override
    public AgentResult run(ModuleTask task, AgentContext context) throws Exception {
        return agentExecutor.execute(
                buildSystemPrompt(task),
                promptTemplateService.formatUserPrompt(task.getModuleName(), task.getCoreComponentIds(), task.getComponents(), context.getModuleTree()),
                getToolNames(),
                context,
                agentProperties.getMaxSteps()
        );
    }

    protected PromptTemplateService getPromptTemplateService() {
        return promptTemplateService;
    }

    protected abstract String buildSystemPrompt(ModuleTask task);

    protected abstract List<String> getToolNames();
}
