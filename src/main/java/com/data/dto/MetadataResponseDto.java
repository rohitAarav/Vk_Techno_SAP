package com.data.dto;

import java.util.List;

import lombok.Data;

@Data
public class MetadataResponseDto {

    private String apiName;
    private int totalFields;
    private List<TypeGroupDto> types;

    
}