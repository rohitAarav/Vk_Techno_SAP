package com.data.dto;

import lombok.Data;
import java.util.List;

@Data
public class MetaResponseWrapperDto {
    private List<MetadataResponseDto> topics;
}