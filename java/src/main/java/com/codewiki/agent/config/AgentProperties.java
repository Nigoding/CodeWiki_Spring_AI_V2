package com.codewiki.agent.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "codewiki.agent")
public class AgentProperties {

    private int maxSteps = 6;
    private int componentThreshold = 8;
    private int coreComponentThreshold = 4;
    private String moduleTreeFilename = "module_tree.json";
    private String overviewFilename = "overview.md";
    private boolean forceRegenerate = false;

    public int getMaxSteps() {
        return maxSteps;
    }

    public void setMaxSteps(int maxSteps) {
        this.maxSteps = maxSteps;
    }

    public int getComponentThreshold() {
        return componentThreshold;
    }

    public void setComponentThreshold(int componentThreshold) {
        this.componentThreshold = componentThreshold;
    }

    public int getCoreComponentThreshold() {
        return coreComponentThreshold;
    }

    public void setCoreComponentThreshold(int coreComponentThreshold) {
        this.coreComponentThreshold = coreComponentThreshold;
    }

    public String getModuleTreeFilename() {
        return moduleTreeFilename;
    }

    public void setModuleTreeFilename(String moduleTreeFilename) {
        this.moduleTreeFilename = moduleTreeFilename;
    }

    public String getOverviewFilename() {
        return overviewFilename;
    }

    public void setOverviewFilename(String overviewFilename) {
        this.overviewFilename = overviewFilename;
    }

    public boolean isForceRegenerate() {
        return forceRegenerate;
    }

    public void setForceRegenerate(boolean forceRegenerate) {
        this.forceRegenerate = forceRegenerate;
    }
}
