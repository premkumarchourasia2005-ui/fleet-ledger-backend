package com.fleetledger.dto;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
@Data @Builder
public class OcrResponse {
    private BigDecimal extractedAmount;
    private Double extractedLiters;
    private Long extractedOdometer;
    private Double confidenceScore;
    private String imageUrl;
}