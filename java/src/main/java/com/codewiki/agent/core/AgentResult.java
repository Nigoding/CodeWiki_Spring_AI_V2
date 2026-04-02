package com.codewiki.agent.core;

public class AgentResult {

    private final boolean success;
    private final String finalContent;
    private final int steps;

    public AgentResult(boolean success, String finalContent, int steps) {
        this.success = success;
        this.finalContent = finalContent;
        this.steps = steps;
    }

    public static AgentResult success(String finalContent, int steps) {
        return new AgentResult(true, finalContent, steps);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getFinalContent() {
        return finalContent;
    }

    public int getSteps() {
        return steps;
    }
}
