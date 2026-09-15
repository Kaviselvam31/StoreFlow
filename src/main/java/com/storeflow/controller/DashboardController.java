package com.storeflow.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.storeflow.dto.EmployeeAttendanceSummaryResponse;
import com.storeflow.dto.InventorySummaryResponse;
import com.storeflow.dto.SalesPurchaseSummaryResponse;
import com.storeflow.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // =========================
    // SALES & PURCHASE SUMMARY
    // =========================
    @GetMapping("/sales-purchase")
    public SalesPurchaseSummaryResponse getSalesPurchaseSummary() {

        return dashboardService.getSalesPurchaseSummary();
    }

    // =========================
    // EMPLOYEE & ATTENDANCE SUMMARY
    // =========================
    @GetMapping("/employee-attendance")
    public EmployeeAttendanceSummaryResponse getEmployeeAttendanceSummary() {

        return dashboardService.getEmployeeAttendanceSummary();
    }

    // =========================
    // INVENTORY SUMMARY
    // =========================
    @GetMapping("/inventory-summary")
    public InventorySummaryResponse getInventorySummary() {

        return dashboardService.getInventorySummary();
    }
}