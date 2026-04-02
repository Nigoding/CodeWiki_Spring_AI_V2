package com.codewiki.agent.tool;

import com.codewiki.agent.core.Tool;
import com.codewiki.agent.core.ToolResult;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;
import com.codewiki.agent.service.DocumentationCommandService;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class GenerateSubModuleDocumentationTool implements Tool {

    private final DocumentationCommandService documentationCommandService;

    public GenerateSubModuleDocumentationTool(DocumentationCommandService documentationCommandService) {
        this.documentationCommandService = documentationCommandService;
    }

    @Override
    public String name() {
        return "generate_sub_module_documentation";
    }

    @Override
    public String description() {
        return "Recursively trigger documentation generation for sub-modules.";
    }

    @Override
    public ToolResult execute(Map<String, Object> args, AgentContext context) throws Exception {
        if (context.getCurrentDepth() >= context.getMaxDepth()) {
            return ToolResult.failure("Max depth reached for module " + context.getCurrentModuleName());
        }

        Object subModules = args.get("subModules");
        if (!(subModules instanceof List)) {
            return ToolResult.failure("Expected args.subModules to be a list");
        }

        @SuppressWarnings("unchecked")
        List<Object> items = (List<Object>) subModules;
        List<String> processed = new ArrayList<String>();
        for (Object item : items) {
            String moduleName = String.valueOf(item);
            if (context.getRegistry().containsKey(moduleName)) {
                processed.add(moduleName + ": skipped (already processed)");
                continue;
            }

            ModuleTask task = new ModuleTask();
            task.setModuleName(moduleName);
            task.setComponents(context.getComponents());
            task.setCoreComponentIds(new ArrayList<String>());
            task.setModulePath(new ArrayList<String>(context.getPathToCurrentModule()));
            task.setWorkingDir(context.getAbsoluteDocsPath());
            task.setRepoPath(context.getAbsoluteRepoPath());
            task.setMaxDepth(context.getMaxDepth());
            task.setCurrentDepth(context.getCurrentDepth() + 1);
            task.setCustomInstructions(context.getCustomInstructions());

            context.getRegistry().put(moduleName, Boolean.TRUE);
            ModuleTree tree = documentationCommandService.generateModule(task);
            context.setModuleTree(tree);
            processed.add(moduleName + ": generated");
        }

        return ToolResult.success(join(processed));
    }

    private String join(List<String> lines) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) {
                builder.append('\n');
            }
            builder.append(lines.get(i));
        }
        return builder.toString();
    }
}
