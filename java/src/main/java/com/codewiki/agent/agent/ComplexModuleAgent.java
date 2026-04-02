package com.codewiki.agent.agent;

import com.codewiki.agent.config.AgentProperties;
import com.codewiki.agent.core.AgentExecutor;
import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.orchestrator.ModuleComplexityEvaluator;
import com.codewiki.agent.prompt.PromptTemplateService;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class ComplexModuleAgent extends BaseDocumentationAgent {

    private final ModuleComplexityEvaluator complexityEvaluator;

    public ComplexModuleAgent(AgentExecutor agentExecutor,
                              PromptTemplateService promptTemplateService,
                              AgentProperties agentProperties,
                              ModuleComplexityEvaluator complexityEvaluator) {
        super(agentExecutor, promptTemplateService, agentProperties);
        this.complexityEvaluator = complexityEvaluator;
    }

    @Override
    public boolean supports(ModuleTask task) {
        return complexityEvaluator.isComplex(task.getComponents(), task.getCoreComponentIds());
    }

    @Override
    public String getAgentName() {
        return "complex-module-agent";
    }

    @Override
    protected String buildSystemPrompt(ModuleTask task) {
        return getPromptTemplateService().formatSystemPrompt(task.getModuleName(), task.getCustomInstructions());
    }

    @Override
    protected List<String> getToolNames() {
        return Arrays.asList(
                "read_code_components",
                "str_replace_editor",
                "generate_sub_module_documentation"
        );
    }
}
