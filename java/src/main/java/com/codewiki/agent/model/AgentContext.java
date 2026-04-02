package com.codewiki.agent.model;

import java.util.List;
import java.util.Map;

public class AgentContext {

    private String absoluteDocsPath;
    private String absoluteRepoPath;
    private Map<String, Object> registry;
    private Map<String, Node> components;
    private List<String> pathToCurrentModule;
    private String currentModuleName;
    private ModuleTree moduleTree;
    private int maxDepth;
    private int currentDepth;
    private String customInstructions;

    public String getAbsoluteDocsPath() {
        return absoluteDocsPath;
    }

    public void setAbsoluteDocsPath(String absoluteDocsPath) {
        this.absoluteDocsPath = absoluteDocsPath;
    }

    public String getAbsoluteRepoPath() {
        return absoluteRepoPath;
    }

    public void setAbsoluteRepoPath(String absoluteRepoPath) {
        this.absoluteRepoPath = absoluteRepoPath;
    }

    public Map<String, Object> getRegistry() {
        return registry;
    }

    public void setRegistry(Map<String, Object> registry) {
        this.registry = registry;
    }

    public Map<String, Node> getComponents() {
        return components;
    }

    public void setComponents(Map<String, Node> components) {
        this.components = components;
    }

    public List<String> getPathToCurrentModule() {
        return pathToCurrentModule;
    }

    public void setPathToCurrentModule(List<String> pathToCurrentModule) {
        this.pathToCurrentModule = pathToCurrentModule;
    }

    public String getCurrentModuleName() {
        return currentModuleName;
    }

    public void setCurrentModuleName(String currentModuleName) {
        this.currentModuleName = currentModuleName;
    }

    public ModuleTree getModuleTree() {
        return moduleTree;
    }

    public void setModuleTree(ModuleTree moduleTree) {
        this.moduleTree = moduleTree;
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
