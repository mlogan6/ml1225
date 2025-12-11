package com.marcuslogan.toolrental.catalog;

import com.marcuslogan.toolrental.domain.Tool;
import com.marcuslogan.toolrental.domain.ToolType;

import java.util.Map;

public class ToolCatalog {
    private final Map<String, Tool> toolsByCode;

    public ToolCatalog() {
        this.toolsByCode = Map.of(
            "LADW", new Tool("LADW",ToolType.LADDER, "Werner"),
            "CHNS", new Tool("CHNS", ToolType.CHAINSAW, "Stihl"),
            "JAKD", new Tool("JAKD", ToolType.JACKHAMMER, "DeWalt"),
            "JAKR", new Tool("JAKR", ToolType.JACKHAMMER, "Ridgid")
        );
    }

    public Tool getToolByCode(String toolCode) {
        return toolsByCode.get(toolCode);
    }
}
