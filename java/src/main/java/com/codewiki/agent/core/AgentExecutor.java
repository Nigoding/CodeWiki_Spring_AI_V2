package com.codewiki.agent.core;

import com.codewiki.agent.llm.ChatRequest;
import com.codewiki.agent.llm.LlmClient;
import com.codewiki.agent.llm.LlmResponse;
import com.codewiki.agent.llm.ToolDefinition;
import com.codewiki.agent.model.AgentContext;
import com.codewiki.agent.tool.ToolRegistry;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class AgentExecutor {

    private final LlmClient llmClient;
    private final ToolRegistry toolRegistry;
    private final AgentActionParser actionParser;

    public AgentExecutor(LlmClient llmClient, ToolRegistry toolRegistry) {
        this.llmClient = llmClient;
        this.toolRegistry = toolRegistry;
        this.actionParser = new AgentActionParser();
    }

    public AgentResult execute(String systemPrompt, String userPrompt, List<String> toolNames,
                               AgentContext context, int maxSteps) throws Exception {
        List<Message> messages = new ArrayList<Message>();
        messages.add(Message.system(systemPrompt));
        messages.add(Message.user(userPrompt));
        List<ToolDefinition> toolDefinitions = toolRegistry.getDefinitions(toolNames);
        Set<String> allowedTools = new HashSet<String>(toolNames);

        for (int step = 1; step <= maxSteps; step++) {
            ChatRequest request = new ChatRequest(messages, toolDefinitions);
            LlmResponse response = llmClient.chat(request);
            AgentAction action = actionParser.parse(response.getContent());

            if ("final".equals(action.getType())) {
                return AgentResult.success(action.getContent(), step);
            }

            if ("tool_call".equals(action.getType())) {
                if (!allowedTools.contains(action.getTool())) {
                    throw new IllegalStateException("Tool is not allowed for current agent: " + action.getTool());
                }
                Tool tool = toolRegistry.getRequired(action.getTool());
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
