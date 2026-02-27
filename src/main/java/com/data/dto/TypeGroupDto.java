package com.data.dto;

import java.util.List;

import lombok.Data;

@Data
public class TypeGroupDto {

    private String typeValue;
    private List<FieldDto> fields;

    
}