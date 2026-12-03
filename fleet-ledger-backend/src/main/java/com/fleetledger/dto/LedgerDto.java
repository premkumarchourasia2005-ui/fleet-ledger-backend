package com.fleetledger.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
@Data @AllArgsConstructor
public class LedgerDto {
    private String clientName;
    private BigDecimal totalBalanceDue;
}