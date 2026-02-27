package com.data.repository;

import com.data.entity.MetadataField;
import com.data.entity.MetadataViewMapping;
import com.data.entity.ViewType;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MetadataViewMappingRepository
        extends JpaRepository<MetadataViewMapping, Long> {

    List<MetadataViewMapping> 
        findByMetadataField_ApiNameAndViewType_ViewName(
            String apiName,
            String viewName
        );

    boolean existsByMetadataFieldAndViewType(
            MetadataField metadataField,
            ViewType viewType
    );

	List<MetadataViewMapping> findByMetadataField(MetadataField field);

}