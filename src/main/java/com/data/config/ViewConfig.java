package com.data.config;

import java.util.List;

public class ViewConfig {

    private final String displayName;
    private final List<String> viewNames;

    public ViewConfig(String displayName, List<String> viewNames) {
        this.displayName = displayName;
        this.viewNames = viewNames;
    }

    public String getDisplayName() {
        return displayName;
    }

    public List<String> getViewNames() {
        return viewNames;
    }
    
    
}