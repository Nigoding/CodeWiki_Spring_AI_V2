package com.codewiki.agent.model;

import java.util.List;
import java.util.Map;

public class ModuleTask {

    private String moduleName;
    private Map<String, Node> components;
    private List<String> coreComponentIds;
    private List<String> modulePath;
    private String workingDir;
    private String repoPath;
    private int maxDepth;
    private int currentDepth;
    private String customInstructions;

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public Map<String, Node> getComponents() {
        return components;
    }

    public void setComponents(Map<String, Node> components) {
        this.components = components;
    }

    public List<String> getCoreComponentIds() {
        return coreComponentIds;
    }

    public void setCoreComponentIds(List<String> coreComponentIds) {
        this.coreComponentIds = coreComponentIds;
    }

    public List<String> getModulePath() {
        return modulePath;
    }

    public void setModulePath(List<String> modulePath) {
        this.modulePath = modulePath;
    }

    public String getWorkingDir() {
        return workingDir;
    }

    public void setWorkingDir(String workingDir) {
        this.workingDir = workingDir;
    }

    public String getRepoPath() {
        return repoPath;
    }

    public void setRepoPath(String repoPath) {
        this.repoPath = repoPath;
    }

    public int getMaxDepth() {
        return maxDepth;
    }

    public void setMaxDepth(int maxDepth) {
        this.maxDepth = maxDepth;
    }

    public int getCurrentDepth() {
        return currentDepth;
    }

    public void setCurrentDepth(int currentDepth) {
        this.currentDepth = currentDepth;
    }

    public String getCustomInstructions() {
        return customInstructions;
    }

    public void setCustomInstructions(String customInstructions) {
        this.customInstructions = customInstructions;
    }
}
