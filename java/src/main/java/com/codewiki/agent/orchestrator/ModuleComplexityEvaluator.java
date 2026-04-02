package com.codewiki.agent.orchestrator;

import com.codewiki.agent.config.AgentProperties;
import com.codewiki.agent.model.Node;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ModuleComplexityEvaluator {

    private final AgentProperties agentProperties;

    public ModuleComplexityEvaluator(AgentProperties agentProperties) {
        this.agentProperties = agentProperties;
    }

    public boolean isComplex(Map<String, Node> components, List<String> coreComponentIds) {
        int componentCount = components == null ? 0 : components.size();
        int coreCount = coreComponentIds == null ? 0 : coreComponentIds.size();
        return componentCount > agentProperties.getComponentThreshold()
                || coreCount > agentProperties.getCoreComponentThreshold();
    }
}
