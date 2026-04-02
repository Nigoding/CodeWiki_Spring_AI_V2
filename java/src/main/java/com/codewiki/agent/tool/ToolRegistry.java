package com.codewiki.agent.tool;

import com.codewiki.agent.core.Tool;
import com.codewiki.agent.llm.ToolDefinition;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class ToolRegistry {

    private final Map<String, Tool> toolByName;

    public ToolRegistry(List<Tool> tools) {
        this.toolByName = new LinkedHashMap<String, Tool>();
        for (Tool tool : tools) {
            toolByName.put(tool.name(), tool);
        }
    }

    public Tool getRequired(String name) {
        Tool tool = toolByName.get(name);
        if (tool == null) {
            throw new IllegalStateException("Tool not registered: " + name);
        }
        return tool;
    }

    public List<ToolDefinition> getDefinitions(List<String> toolNames) {
        List<ToolDefinition> definitions = new ArrayList<ToolDefinition>();
        for (String toolName : toolNames) {
            Tool tool = getRequired(toolName);
            definitions.add(new ToolDefinition(tool.name(), tool.description()));
        }
        return definitions;
    }
}
