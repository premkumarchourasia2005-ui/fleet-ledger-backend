package com.fleetledger.controller;
import com.fleetledger.dto.LedgerDto;
import com.fleetledger.dto.TripReportDto;
import com.fleetledger.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;
    @GetMapping("/trip/{tripId}")
    public ResponseEntity<TripReportDto> getTripAnalytics(@PathVariable Long tripId) {
        return ResponseEntity.ok(reportService.getTripAnalytics(tripId));
    }
    @GetMapping("/udhaar-ledger")
    public ResponseEntity<List<LedgerDto>> getPartyUdhaarLedger() {
        return ResponseEntity.ok(reportService.getPartyUdhaarLedger());
    }
}