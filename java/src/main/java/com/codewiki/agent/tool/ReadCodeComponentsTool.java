package com.codewiki.agent.tool;

import com.codewiki.agent.core.Tool;
import com.codewiki.agent.core.ToolResult;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.model.Node;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class ReadCodeComponentsTool implements Tool {

    @Override
    public String name() {
        return "read_code_components";
    }

    @Override
    public String description() {
        return "Read code components by component id and return code snippets plus summaries.";
    }

    @Override
    public ToolResult execute(Map<String, Object> args, AgentContext context) {
        Object requested = args.get("componentIds");
        if (!(requested instanceof List)) {
            return ToolResult.failure("Expected args.componentIds to be a list");
        }

        @SuppressWarnings("unchecked")
        List<Object> componentIds = (List<Object>) requested;
        List<String> blocks = new ArrayList<String>();
        for (Object value : componentIds) {
            String componentId = String.valueOf(value);
            Node node = context.getComponents().get(componentId);
            if (node == null) {
                blocks.add("Component not found: " + componentId);
                continue;
            }

            StringBuilder builder = new StringBuilder();
            builder.append("id: ").append(componentId).append('\n');
            builder.append("displayName: ").append(nullSafe(node.getDisplayName())).append('\n');
            builder.append("filePath: ").append(nullSafe(node.getFilePath())).append('\n');
            builder.append("summary: ").append(nullSafe(node.getSummary())).append('\n');
            builder.append("code:\n").append(nullSafe(node.getCode()));
            blocks.add(builder.toString());
        }

        return ToolResult.success(join(blocks));
    }

    private String nullSafe(String value) {
        return value == null ? "" : value;
    }

    private String join(List<String> lines) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) {
                builder.append("\n\n---\n\n");
            }
            builder.append(lines.get(i));
        }
        return builder.toString();
    }
}
