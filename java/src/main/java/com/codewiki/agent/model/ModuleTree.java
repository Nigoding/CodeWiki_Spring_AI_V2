package com.codewiki.agent.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModuleTree {

    private Map<String, Object> values = new LinkedHashMap<String, Object>();

    public Map<String, Object> getValues() {
        return values;
    }

    public void setValues(Map<String, Object> values) {
        this.values = values;
    }

    public void put(String key, Object value) {
        values.put(key, value);
    }
}
