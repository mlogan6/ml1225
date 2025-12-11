package com.marcuslogan.toolrental.domain;

import java.util.Objects;

public class Tool {
    private final String toolCode;
    private final ToolType type;
    private final String brand;

    public Tool (String toolCode, ToolType type, String brand) {
        this.toolCode = Objects.requireNonNull(toolCode, "tool code must not be empty");
        this.type = Objects.requireNonNull(type, "type must not be empty");
        this.brand = Objects.requireNonNull(brand, "tool code must not be empty");
    }

    public String getToolCode() {
        return toolCode;
    }
    public ToolType getType() {
        return type;
    }
    public String getBrand() {
        return brand;
    }
}
