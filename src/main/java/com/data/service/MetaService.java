package com.data.service;

import com.data.dto.*;
import com.data.entity.MetadataField;
import com.data.entity.MetadataViewMapping;
import com.data.repository.MetadataFieldRepository;
import com.data.repository.MetadataViewMappingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service; 

import java.util.*;

@Service
@RequiredArgsConstructor
public class MetaService {

    private final MetadataFieldRepository fieldRepo;
    private final MetadataViewMappingRepository viewMappingRepo;

    public MetaResponseWrapperDto getMetadataByTopics(List<String> topics) {

        List<MetadataResponseDto> resultList = new ArrayList<>();

        for (String apiName : topics) {

            List<MetadataField> allFields =
                    fieldRepo.findByApiName(apiName);

            if (allFields.isEmpty()) continue;

            MetadataResponseDto response =
                    new MetadataResponseDto();

            response.setApiName(apiName);
            response.setTotalFields(allFields.size());

            Map<String, List<FieldDto>> groupedByType =
                    new LinkedHashMap<>();

            for (MetadataField field : allFields) {

                String typeValue = field.getTypeValue();

                List<MetadataViewMapping> mappings =
                        viewMappingRepo.findByMetadataField(field);

                if (mappings.isEmpty()) continue;

                String displayName = null;
                List<String> views = new ArrayList<>();

                for (MetadataViewMapping mapping : mappings) {

                    views.add(
                            mapping.getViewType()
                                   .getViewName());

                    if (displayName == null) {
                        displayName =
                                mapping.getDisplayName();
                    }
                }

                FieldDto fieldDto = new FieldDto();
                fieldDto.setDisplayName(displayName);
                fieldDto.setJsonPath(field.getJsonPath());
                fieldDto.setViews(views);

                groupedByType
                        .computeIfAbsent(
                                typeValue == null ? "" : typeValue,
                                k -> new ArrayList<>())
                        .add(fieldDto);
            }

            List<TypeGroupDto> typeGroups =
                    new ArrayList<>();

            for (Map.Entry<String, List<FieldDto>> entry
                    : groupedByType.entrySet()) {

                TypeGroupDto typeGroup =
                        new TypeGroupDto();

                typeGroup.setTypeValue(entry.getKey());
                typeGroup.setFields(entry.getValue());

                typeGroups.add(typeGroup);
            }

            response.setTypes(typeGroups);

            resultList.add(response);
        }

        MetaResponseWrapperDto wrapper =
                new MetaResponseWrapperDto();

        wrapper.setTopics(resultList);

        return wrapper;
    }
}