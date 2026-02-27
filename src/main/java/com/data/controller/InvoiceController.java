package com.data.controller;

import com.data.dto.MetadataResponseDto;
import com.data.service.InvoiceService;
import com.fasterxml.jackson.databind.JsonNode;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

   
    @PostMapping("/scan")
    public ResponseEntity<MetadataResponseDto> scanAndStore(
            @RequestBody JsonNode request) {

        invoiceService.scanAndStore(request);

        MetadataResponseDto response =
                invoiceService.getMetadataResponse();

        return ResponseEntity.ok(response);
    }
}
