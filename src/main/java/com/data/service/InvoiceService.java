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
public class InvoiceService {

    private final MetadataFieldRepository fieldRepo;

	private final MetadataViewMappingRepository viewMappingRepo;
    private final ViewTypeRepository viewTypeRepo;
    
    public InvoiceService(MetadataFieldRepository fieldRepo, MetadataViewMappingRepository viewMappingRepo,
			ViewTypeRepository viewTypeRepo) {
		super();
		this.fieldRepo = fieldRepo;
		this.viewMappingRepo = viewMappingRepo;
		this.viewTypeRepo = viewTypeRepo;
	}

 
    private static final Map<String, ViewConfig>DEFAULT_DISPLAY_MAPPING = Map.ofEntries(
    	
    	
    		   Map.entry("systemName",new ViewConfig("System Name", List.of("TABLE","POPUP"))),
    			
    		   Map.entry("recTyp",new ViewConfig("Record Type", List.of("POPUP"))),
    		   
               Map.entry("ref",new ViewConfig("Reference Number", List.of("TABLE","POPUP"))),
               
               Map.entry("id",new ViewConfig("Invoice ID", List.of("POPUP"))),
               
               Map.entry("iDate",new ViewConfig(" iDate", List.of("POPUP"))),
               
               Map.entry("iTime",new ViewConfig("Invoice Time", List.of("POPUP"))),
               
               Map.entry("totalRec",new ViewConfig("Total Records", List.of("POPUP"))),
               
               Map.entry("actio",new ViewConfig("Action", List.of("POPUP"))),
              
               Map.entry("bukrs",new ViewConfig("Company Code", List.of("POPUP"))),
               
               Map.entry("blart",new ViewConfig("Document", List.of("POPUP"))),
               
               Map.entry("invdT",new ViewConfig("Invoice Date", List.of("TABLE","POPUP"))),
               
               Map.entry("belNr",new ViewConfig("Invoice Number", List.of("TABLE","POPUP"))),
               
               Map.entry("waers",new ViewConfig("Currency", List.of("POPUP"))),
               
               Map.entry("kursf",new ViewConfig("Exchange Rate", List.of("POPUP"))),
               
               Map.entry("wwert",new ViewConfig("Transaction Value", List.of("POPUP"))),
               
               Map.entry("bkTxt",new ViewConfig("Document Text", List.of("POPUP"))),
               
               Map.entry("umskZ",new ViewConfig("Specials G/L indicator", List.of("POPUP"))),
               
               Map.entry("kunnr",new ViewConfig("Customer Code", List.of("TABLE","POPUP"))),
               		   
               Map.entry("dmbe1",new ViewConfig("Local Currency", List.of("POPUP"))),
            		   
               Map.entry("dmbe2",new ViewConfig("USD Currency", List.of("POPUP"))),
            		   
               Map.entry("gsber",new ViewConfig("Business Area", List.of("POPUP"))),
               
               Map.entry("zfbdt",new ViewConfig("Baseline Date", List.of("POPUP"))),
               
               Map.entry("uzawe",new ViewConfig("Payment Method", List.of("POPUP"))),
               
               Map.entry("zzpycolfsc",new ViewConfig("Payment collection FSC", List.of("POPUP"))),
               
               Map.entry("apflg",new ViewConfig("Transcation Value", List.of("POPUP"))),
               
               Map.entry("actpo",new ViewConfig("Document", List.of("POPUP"))),
               
               Map.entry("vessel",new ViewConfig("Vessel Name", List.of("POPUP"))),
               
               Map.entry("voyage",new ViewConfig("Voyage Number", List.of("POPUP"))),
               
               Map.entry("zzbound",new ViewConfig("Bound(Inbound/Outbound)", List.of("POPUP"))),
               
               Map.entry("blnum",new ViewConfig("Bill Of Landing", List.of("POPUP"))),
               
               Map.entry("menge",new ViewConfig("Quantity", List.of("POPUP"))),
               
               Map.entry("meins",new ViewConfig("Unit Of Measure", List.of("POPUP"))),
               
               Map.entry("hkonttax",new ViewConfig("Tax G/L Account", List.of("POPUP"))),
               
               Map.entry("dmbe1tax",new ViewConfig("Tax Amount 1", List.of("POPUP"))),
               
               Map.entry("dmbe1taxbase",new ViewConfig("Tax Base Amount 1", List.of("POPUP"))),
               
               Map.entry("dmbe2tax",new ViewConfig("Tax Amount 2", List.of("POPUP"))),
               
               Map.entry("dmbe2taxbase",new ViewConfig("Tax Base Amount 2", List.of("POPUP"))),
               
               Map.entry("mwskz",new ViewConfig("Tax Code", List.of("POPUP"))),
               
               Map.entry("sgtxt",new ViewConfig("Line Item Text", List.of("POPUP"))),
               
               Map.entry("prctr",new ViewConfig("Profit Center", List.of("POPUP"))),
               
               Map.entry("hkont",new ViewConfig("G/L Account", List.of("POPUP"))),
               
               Map.entry("lstMl",new ViewConfig("Last Modified Date", List.of("POPUP"))),
               
               Map.entry("zzactdate",new ViewConfig("Actual Activity Date", List.of("POPUP"))),
               
               Map.entry("zzactfsc",new ViewConfig("Actual FSC", List.of("POPUP"))),
               
               Map.entry("zzreportp",new ViewConfig("Reporting Point", List.of("POPUP"))),
               
               Map.entry("ww006",new ViewConfig("Withholding Tax Code 1", List.of("POPUP"))),
               
               Map.entry("ww003",new ViewConfig("Withholding Tax Base 1", List.of("POPUP"))),
               
               Map.entry("ww004",new ViewConfig("Withholding Tax Amount 1", List.of("POPUP"))),
               
               Map.entry("ww005",new ViewConfig("Withholding Tax Code 2", List.of("POPUP"))),
               
               Map.entry("bupla",new ViewConfig("Business", List.of("POPUP"))),
               
               Map.entry("commission",new ViewConfig("Amounts", List.of("POPUP"))),
               
               Map.entry("onetime",new ViewConfig("Charges", List.of("POPUP"))),
               
               Map.entry("name",new ViewConfig("Customer's name", List.of("POPUP"))),
               
               Map.entry("address",new ViewConfig("Customer's country", List.of("POPUP"))),
               
               Map.entry("tax1",new ViewConfig("Tax1", List.of("POPUP"))),
               
               Map.entry("tax2",new ViewConfig("Tax2", List.of("POPUP"))),
               
               Map.entry("tax3",new ViewConfig("Tax3", List.of("POPUP"))),
               
               Map.entry("equipNo",new ViewConfig("Logistics", List.of("POPUP"))),
               
               Map.entry("poNumber",new ViewConfig("PO Number", List.of("POPUP"))),
               
               Map.entry("chargeCode",new ViewConfig("Charge Code", List.of("POPUP"))),
               
               Map.entry("maYN",new ViewConfig("Flags", List.of("POPUP")))
            				 
    );

    
    public void scanAndStore(JsonNode request) {


        Iterator<Map.Entry<String, JsonNode>> rootFields =
                request.fields();

        while (rootFields.hasNext()) {

            Map.Entry<String, JsonNode> entry =
                    rootFields.next();

            String fieldKey = entry.getKey();

            
            if ("item".equals(fieldKey)) continue;

            String typeValue = "";  
            String jsonPath = fieldKey;

            processField("invoice", typeValue, fieldKey,
                    jsonPath, entry.getValue());
        }


        JsonNode item = request.path("item");

        if (!item.isArray()) return;

        for (JsonNode node : item) {

            String typeValue =
                    node.path("type").asText(null);

            Iterator<Map.Entry<String, JsonNode>> fields =
                    node.fields();

            while (fields.hasNext()) {

                Map.Entry<String, JsonNode> entry =
                        fields.next();

                String fieldKey = entry.getKey();

                if ("type".equals(fieldKey)) continue;

                String jsonPath = "item[]." + fieldKey;

                processField("invoice", typeValue,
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
			
			MetadataField metadataField =
			fieldRepo.findByApiNameAndJsonPathAndTypeValue(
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
			                  valueNode.getNodeType().name());
			          newField.setTypeValue(typeValue);
			
			          return fieldRepo.save(newField);
			      });
			
			
			ViewConfig config = DEFAULT_DISPLAY_MAPPING.get(fieldKey);
			
			if (config == null) return;
			
			for (String viewName : config.getViewNames()) {
					
					ViewType viewType =
					  viewTypeRepo.findByViewName(viewName)
					          .orElseGet(() -> {
					              ViewType vt = new ViewType();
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
					
					mapping.setMetadataField(metadataField);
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
                  fieldRepo.findByApiName("invoice");

          MetadataResponseDto response =
                  new MetadataResponseDto();

          response.setApiName("invoice");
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