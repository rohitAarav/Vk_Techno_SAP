package com.data.repository;

import com.data.entity.MetadataField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MetadataFieldRepository
        extends JpaRepository<MetadataField, Long> {

    Optional<MetadataField> findByApiNameAndJsonPathAndTypeValue(
            String apiName,
            String jsonPath,
            String typeValue
    );

	List<MetadataField> findByApiName(String string);
}