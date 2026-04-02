package com.codewiki.agent.core;

import com.codewiki.agent.llm.ChatRequest;
import com.codewiki.agent.llm.LlmClient;
import com.codewiki.agent.llm.LlmResponse;
import com.codewiki.agent.llm.ToolDefinition;
import com.codewiki.agent.model.AgentContext;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LoopingDocumentationAgent implements DocumentationAgent {

    private final LlmClient llmClient;
    private final Map<String, Tool> toolByName;
    private final String systemPrompt;
    private final int maxSteps;
    private final AgentActionParser actionParser;

    public LoopingDocumentationAgent(LlmClient llmClient, List<Tool> tools, String systemPrompt, int maxSteps) {
        this.llmClient = llmClient;
        this.toolByName = new LinkedHashMap<String, Tool>();
        for (Tool tool : tools) {
            this.toolByName.put(tool.name(), tool);
        }
        this.systemPrompt = systemPrompt;
        this.maxSteps = maxSteps;
        this.actionParser = new AgentActionParser();
    }

    @Override
    public AgentResult run(String userPrompt, AgentContext context) throws Exception {
        List<Message> messages = new ArrayList<Message>();
        messages.add(Message.system(systemPrompt));
        messages.add(Message.user(userPrompt));
        List<ToolDefinition> toolDefinitions = new ArrayList<ToolDefinition>();
        for (Tool tool : toolByName.values()) {
            toolDefinitions.add(new ToolDefinition(tool.name(), tool.description()));
        }

        for (int step = 1; step <= maxSteps; step++) {
            ChatRequest request = new ChatRequest(messages, toolDefinitions);
            LlmResponse response = llmClient.chat(request);
            AgentAction action = actionParser.parse(response.getContent());

            if ("final".equals(action.getType())) {
                return AgentResult.success(action.getContent(), step);
            }

            if ("tool_call".equals(action.getType())) {
                Tool tool = toolByName.get(action.getTool());
                if (tool == null) {
                    throw new IllegalStateException("Requested tool is not registered: " + action.getTool());
                }

                ToolResult result = tool.execute(action.getArgs(), context);
                messages.add(Message.assistant(response.getContent()));
                messages.add(Message.tool(tool.name(), result.toPromptText()));
                continue;
            }

            throw new IllegalStateException("Unsupported action type: " + action.getType());
        }

        throw new IllegalStateException("Agent exceeded max steps: " + maxSteps);
    }
}
