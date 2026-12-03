package com.fleetledger.controller;
import com.fleetledger.dto.OcrResponse;
import com.fleetledger.model.enums.ScanType;
import com.fleetledger.service.ocr.OcrExtractionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/ocr")
@RequiredArgsConstructor
public class OcrController {
    private final OcrExtractionService ocrService;
    
    @PostMapping(value = "/extract", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<OcrResponse> extractOcr(
            @RequestParam("file") MultipartFile file,
            @RequestParam("scanType") ScanType scanType) {
        return ResponseEntity.ok(ocrService.extractData(file, scanType));
    }
}