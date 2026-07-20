package com.technova.eshop.controller;

import com.technova.eshop.dto.RevenueResponse;
import com.technova.eshop.service.RevenueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/revenue")
public class AdminRevenueController {

    private final RevenueService revenueService;

    public AdminRevenueController(RevenueService revenueService) {
        this.revenueService = revenueService;
    }

    @GetMapping
    public ResponseEntity<RevenueResponse> getRevenueStatistics() {
        return ResponseEntity.ok(revenueService.getRevenueStatistics());
    }
}
