package com.codewiki.agent.prompt;

import com.codewiki.agent.model.ModuleTree;
import com.codewiki.agent.model.Node;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PromptTemplateService {

    public String formatSystemPrompt(String moduleName, String customInstructions) {
        return "You are a documentation generation agent for module '" + moduleName + "'. "
                + "You may read code, write markdown, and request sub-module generation when needed. "
                + "Always return a single JSON object matching the agreed protocol. "
                + appendCustomInstructions(customInstructions);
    }

    public String formatLeafSystemPrompt(String moduleName, String customInstructions) {
        return "You are a leaf-module documentation generation agent for module '" + moduleName + "'. "
                + "Focus on analyzing the provided code components and producing the final markdown efficiently. "
                + "Do not request sub-module generation. Always return a single JSON object matching the agreed protocol. "
                + appendCustomInstructions(customInstructions);
    }

    public String formatUserPrompt(String moduleName, List<String> coreComponentIds,
                                   Map<String, Node> components, ModuleTree moduleTree) {
        StringBuilder builder = new StringBuilder();
        builder.append("Generate documentation for module: ").append(moduleName).append('\n');
        builder.append("Core component ids: ").append(coreComponentIds).append('\n');
        builder.append("Available component count: ").append(components == null ? 0 : components.size()).append('\n');
        builder.append("Current module tree snapshot: ").append(moduleTree == null ? "{}" : moduleTree.getValues()).append('\n');
        builder.append("Use tools only when necessary. When you are ready, return {\"type\":\"final\",\"content\":\"...markdown...\"}.");
        return builder.toString();
    }

    private String appendCustomInstructions(String customInstructions) {
        if (customInstructions == null || customInstructions.trim().isEmpty()) {
            return "";
        }
        return " Additional instructions: " + customInstructions.trim();
    }
}
