package com.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
    name = "metadata_field",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"api_name", "json_path", "type_value"}
    )
)
@Getter
@Setter
public class MetadataField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "api_name", nullable = false)
    private String apiName;

    @Column(name = "json_path", nullable = false)
    private String jsonPath;

    @Column(name = "field_key", nullable = false)
    private String fieldKey;

    @Column(name = "data_type")
    private String dataType;

    @Column(name = "type_value")
    private String typeValue;
}