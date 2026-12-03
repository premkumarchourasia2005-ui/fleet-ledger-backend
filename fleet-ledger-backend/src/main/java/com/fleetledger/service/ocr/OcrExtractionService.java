package com.fleetledger.service.ocr;
import com.fleetledger.dto.OcrResponse;
import com.fleetledger.model.enums.ScanType;
import org.springframework.web.multipart.MultipartFile;
public interface OcrExtractionService {
    OcrResponse extractData(MultipartFile image, ScanType scanType);
}