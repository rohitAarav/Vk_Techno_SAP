package com.data.dto;

import lombok.Data;
import java.util.List;

@Data
public class FieldDto {

    private String displayName;
    private String jsonPath;
    private List<String> views;
}