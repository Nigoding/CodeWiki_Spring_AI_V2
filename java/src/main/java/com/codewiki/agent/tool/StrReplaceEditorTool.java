package com.codewiki.agent.tool;

import com.codewiki.agent.core.Tool;
import com.codewiki.agent.core.ToolResult;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.repository.DocRepository;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class StrReplaceEditorTool implements Tool {

    private final DocRepository docRepository;

    public StrReplaceEditorTool(DocRepository docRepository) {
        this.docRepository = docRepository;
    }

    @Override
    public String name() {
        return "str_replace_editor";
    }

    @Override
    public String description() {
        return "Write or replace the markdown document for the current module.";
    }

    @Override
    public ToolResult execute(Map<String, Object> args, AgentContext context) throws Exception {
        Object content = args.get("content");
        if (content == null) {
            return ToolResult.failure("Expected args.content");
        }

        String markdown = String.valueOf(content);
        docRepository.writeModuleDoc(context.getAbsoluteDocsPath(), context.getCurrentModuleName(), markdown);
        context.getModuleTree().put(context.getCurrentModuleName(), "generated");
        return ToolResult.success("Wrote markdown for module " + context.getCurrentModuleName());
    }
}
