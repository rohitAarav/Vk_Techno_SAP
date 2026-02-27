package com.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
    name = "metadata_view_mapping",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"metadata_field_id", "view_type_id"}
    )
)
@Getter
@Setter
public class MetadataViewMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "metadata_field_id", nullable = false)
    private MetadataField metadataField;

    @ManyToOne
    @JoinColumn(name = "view_type_id", nullable = false)
    private ViewType viewType;

    @Column(name = "display_name")
    private String displayName;
    
    @Column(name = "display_order")
    private Integer displayOrder;

}