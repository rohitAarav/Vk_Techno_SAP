package com.data.service;

import com.data.config.ViewConfig;
import com.data.dto.FieldDto;
import com.data.dto.MetadataResponseDto;
import com.data.dto.TypeGroupDto;
import com.data.entity.MetadataField;
import com.data.entity.MetadataViewMapping;
import com.data.entity.ViewType;
import com.data.repository.MetadataFieldRepository;
import com.data.repository.MetadataViewMappingRepository;
import com.data.repository.ViewTypeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PoService {

    private final MetadataFieldRepository fieldRepo;
    private final MetadataViewMappingRepository viewMappingRepo;
    private final ViewTypeRepository viewTypeRepo;

    public PoService(MetadataFieldRepository fieldRepo,
                     MetadataViewMappingRepository viewMappingRepo,
                     ViewTypeRepository viewTypeRepo) {
        this.fieldRepo = fieldRepo;
        this.viewMappingRepo = viewMappingRepo;
        this.viewTypeRepo = viewTypeRepo;
    }


    private static final Map<String, Map<String, ViewConfig>> PO_RULES =
            Map.of(
            		
            		"",Map.ofEntries(
            				Map.entry("systemName", new ViewConfig("System Name", List.of("TABLE","POPUP"))),
            				
            				Map.entry("ivTest", new ViewConfig("Test Indicator", List.of("POPUP")))
            				
            				),
            		"H",Map.ofEntries(
            				Map.entry("code",new ViewConfig("Reference Number", List.of("TABLE","POPUP")))
            				
            				),
            		

                    "BH", Map.ofEntries(

                            Map.entry("ebeln",new ViewConfig("PO Number",List.of("TABLE", "POPUP"))),

                            Map.entry("code",new ViewConfig("PO Header Code",List.of("POPUP"))),

                            Map.entry("docDate",new ViewConfig("PO Document Date",List.of("POPUP"))),

                            Map.entry("bukrs",new ViewConfig("Company Code",List.of("TABLE", "POPUP"))),

                            Map.entry("bsart",new ViewConfig("PO Type",List.of("POPUP"))),

                            Map.entry("lifnr",new ViewConfig("Vendor Code",List.of("TABLE", "POPUP"))),  

                            Map.entry("ekorg",new ViewConfig("Purchasing Org",List.of("POPUP"))),

                            Map.entry("ekgrp",new ViewConfig("Purchasing Group",List.of("POPUP"))),
                            
                            Map.entry("waers",new ViewConfig("Currency", List.of("POPUP"))),
                            
                            Map.entry("wkurs",new ViewConfig("Exchange Rate", List.of("POPUP"))),
                            
                            Map.entry("bedat",new ViewConfig("PO Creation Date", List.of("POPUP"))),
                            
                            Map.entry("ihrez",new ViewConfig("Your Reference", List.of("POPUP"))),
                            
                            Map.entry("hdText",new ViewConfig("Header Text", List.of("POPUP")))
                    ),
                    
                    "BI", Map.ofEntries(
                    		
                    		Map.entry("type",new ViewConfig("Record type", List.of("POPUP"))),
                    		
                    		Map.entry("ebeln",new ViewConfig("Purchase Order Number", List.of("POPUP"))),
                    		
                    		Map.entry("code",new ViewConfig("Processing sequence indicator", List.of("POPUP"))),
                    		
                    		Map.entry("ebelp",new ViewConfig("PO Item Number", List.of("POPUP"))),
                    		
                    		Map.entry("matnr",new ViewConfig("Material Number", List.of("POPUP"))),
                    		
                    		Map.entry("menge",new ViewConfig("Order Quantity", List.of("POPUP"))),
                    		
                    		Map.entry("meins",new ViewConfig("Order Unit", List.of("POPUP"))),
                    		
                    		Map.entry("eindt",new ViewConfig("Delivery Date", List.of("POPUP"))),
                    		
                    		Map.entry("netpr",new ViewConfig("Net Price", List.of("POPUP"))),
                    		
                    		Map.entry("peinh",new ViewConfig("Price Unit", List.of("POPUP"))),
                    		
                    		Map.entry("bprme",new ViewConfig("Order Price Unit", List.of("POPUP"))),
                    		
                    		Map.entry("sakto",new ViewConfig("G/L Account", List.of("POPUP"))),
                    		
                    		Map.entry("gsber",new ViewConfig("Business Area",List.of("POPUP"))),
                    		
                    		Map.entry("kostl",new ViewConfig("Cost Center", List.of("POPUP"))),
                    		
                    		Map.entry("werks",new ViewConfig("Shipping Location", List.of("POPUP"))),
                    		
                    		Map.entry("zzactdata",new ViewConfig("Actual Activity Date", List.of("POPUP"))),
                    		
                    		Map.entry("zzbound",new ViewConfig("Shipping Direction", List.of("POPUP"))),
                    		
                    		Map.entry("poletdDate",new ViewConfig("PO ETD Date", List.of("POPUP"))),
                    		
                    		Map.entry("status",new ViewConfig("Processing Status", List.of("POPUP"))),
                    		
                    		Map.entry("zzactfsc",new ViewConfig("Actual FSC", List.of("POPUP"))),
                    		
                    		Map.entry("zzpycolfsc",new ViewConfig("Payment Collection FSC", List.of("POPUP")))
                    		

                    		
                    		)
            );

    
    
    public void scanAndStore(JsonNode request) {


        Iterator<Map.Entry<String, JsonNode>> rootFields =
                request.fields();

        while (rootFields.hasNext()) {

            Map.Entry<String, JsonNode> entry =
                    rootFields.next();

            String fieldKey = entry.getKey();

            
            if ("ctData".equals(fieldKey)) continue;

            String typeValue = "";  
            String jsonPath = fieldKey;

            processField("po", typeValue, fieldKey,
                    jsonPath, entry.getValue());
        }



        JsonNode ctData = request.path("ctData");

        if (!ctData.isArray()) return;

        for (JsonNode node : ctData) {

            String typeValue =
                    node.path("type").asText(null);

            Iterator<Map.Entry<String, JsonNode>> fields =
                    node.fields();

            while (fields.hasNext()) {

                Map.Entry<String, JsonNode> entry =
                        fields.next();

                String fieldKey = entry.getKey();

                if ("type".equals(fieldKey)) continue;

                String jsonPath = "ctData[]." + fieldKey;

                processField("po", typeValue,
                        fieldKey, jsonPath,
                        entry.getValue());
               
            }
        }
    }
    
      private void processField(String apiName,
				            String typeValue,
				            String fieldKey,
				            String jsonPath,
				            JsonNode valueNode) {
				
							MetadataField metadataField =fieldRepo.findByApiNameAndJsonPathAndTypeValue(
							              apiName,
							              jsonPath,
							              typeValue)
							      .orElseGet(() -> {
							
							          MetadataField newField =
							                  new MetadataField();
							
							          newField.setApiName(apiName);
							          newField.setJsonPath(jsonPath);
							          newField.setFieldKey(fieldKey);
							          newField.setDataType(
							                  valueNode.getNodeType()
							                          .name());
							          newField.setTypeValue(typeValue);
							
							          return fieldRepo.save(newField);
							      });
				
				
				Map<String, ViewConfig> typeRules =
				PO_RULES.get(typeValue);
				
				if (typeRules == null) return;
				
				ViewConfig config =
				typeRules.get(fieldKey);
				
				if (config == null) return;
				
				for (String viewName :
				config.getViewNames()) {
				
				ViewType viewType =
				  viewTypeRepo.findByViewName(viewName)
				          .orElseGet(() -> {
				              ViewType vt =
				                      new ViewType();
				              vt.setViewName(viewName);
				              return viewTypeRepo.save(vt);
				          });
				
				boolean exists =
				  viewMappingRepo
				          .existsByMetadataFieldAndViewType(
				                  metadataField,
				                  viewType);
				
				if (!exists) {
				
				MetadataViewMapping mapping =
				      new MetadataViewMapping();
				
				mapping.setMetadataField(
				      metadataField);
				mapping.setViewType(viewType);
				mapping.setDisplayName(
				      config.getDisplayName());
				mapping.setDisplayOrder(1);
				
				viewMappingRepo.save(mapping);
				}
				}
				}

    
    public MetadataResponseDto getMetadataResponse() {

        List<MetadataField> allFields =
                fieldRepo.findByApiName("po");

        MetadataResponseDto response =
                new MetadataResponseDto();

        response.setApiName("po");
        response.setTotalFields(allFields.size());

        Map<String, List<FieldDto>> groupedByType =
                new LinkedHashMap<>();

        for (MetadataField field : allFields) {

            String typeValue = field.getTypeValue();

            List<MetadataViewMapping> mappings =
                    viewMappingRepo.findByMetadataField(field);

            if (mappings.isEmpty()) {
                continue;   
            }

           
            String displayName =
                    mappings.get(0).getDisplayName();

            List<String> viewNames = new ArrayList<>();

            for (MetadataViewMapping mapping : mappings) {
                viewNames.add(
                        mapping.getViewType().getViewName());
            }

            FieldDto fieldDto = new FieldDto();
            fieldDto.setDisplayName(displayName);
            fieldDto.setJsonPath(field.getJsonPath());
            fieldDto.setViews(viewNames);

            groupedByType
                    .computeIfAbsent(typeValue,
                            k -> new ArrayList<>())
                    .add(fieldDto);
        }

        List<TypeGroupDto> typeGroups =
                new ArrayList<>();

        for (Map.Entry<String, List<FieldDto>> entry
                : groupedByType.entrySet()) {

            TypeGroupDto typeGroup = new TypeGroupDto();
            typeGroup.setTypeValue(entry.getKey());
            typeGroup.setFields(entry.getValue());

            typeGroups.add(typeGroup);
        }

        response.setTypes(typeGroups);

        return response;
    }
       

}
