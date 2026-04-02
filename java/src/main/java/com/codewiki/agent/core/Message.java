package com.codewiki.agent.core;

public class Message {

    private final String role;
    private final String content;
    private final String name;

    public Message(String role, String content, String name) {
        this.role = role;
        this.content = content;
        this.name = name;
    }

    public static Message system(String content) {
        return new Message("system", content, null);
    }

    public static Message user(String content) {
        return new Message("user", content, null);
    }

    public static Message assistant(String content) {
        return new Message("assistant", content, null);
    }

    public static Message tool(String name, String content) {
        return new Message("tool", content, name);
    }

    public String getRole() {
        return role;
    }

    public String getContent() {
        return content;
    }

    public String getName() {
        return name;
    }
}
