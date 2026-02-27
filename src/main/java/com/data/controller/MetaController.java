package com.data.controller;

import com.data.dto.MetaResponseWrapperDto;
import com.data.dto.RequestDTO;
import com.data.service.MetaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MetaController {

    private final MetaService metaService;

    @PostMapping("/metaResponse")
    public MetaResponseWrapperDto getMetaResponse(
            @RequestBody RequestDTO request) {

        return metaService
                .getMetadataByTopics(request.getTopic());
    }
}