package com.fleetledger.service.ocr;
import com.fleetledger.dto.OcrResponse;
import com.fleetledger.model.enums.ScanType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class MockOcrServiceImpl implements OcrExtractionService {
    @Override
    public OcrResponse extractData(MultipartFile image, ScanType scanType) {
        String mockUrl = "https://storage.provider/" + UUID.randomUUID() + "-" + image.getOriginalFilename();
        switch (scanType) {
            case ODOMETER:
                return OcrResponse.builder().extractedOdometer(124560L).confidenceScore(0.95).imageUrl(mockUrl).build();
            case FUEL_BILL:
                return OcrResponse.builder().extractedAmount(new BigDecimal("4500.00")).extractedLiters(48.5).confidenceScore(0.92).imageUrl(mockUrl).build();
            case RECEIPT:
                return OcrResponse.builder().extractedAmount(new BigDecimal("1200.00")).confidenceScore(0.88).imageUrl(mockUrl).build();
            default:
                throw new IllegalArgumentException("Unknown scan type");
        }
    }
}