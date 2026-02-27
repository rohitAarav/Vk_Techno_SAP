package com.data.controller;

import com.data.dto.MetadataResponseDto;
import com.data.service.PoService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/po")
public class PoController {

    private final PoService poService;

    public PoController(PoService poService) {
        this.poService = poService;
    }

 
    
    
    @PostMapping("/scan")
    public ResponseEntity<MetadataResponseDto> scanAndStore(
            @RequestBody JsonNode request) {

        poService.scanAndStore(request);

        MetadataResponseDto response =
                poService.getMetadataResponse();

        return ResponseEntity.ok(response);
    }
}

