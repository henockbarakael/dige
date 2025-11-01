package org.epstesige.dto;

import java.util.Map;

public class Form {
    private Map<String, String> data;
    private String type;

    public String get(String key) {
        return data != null ? data.get(key) : null;
    }

    public void setData(Map<String, String> data) {
        this.data = data;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
