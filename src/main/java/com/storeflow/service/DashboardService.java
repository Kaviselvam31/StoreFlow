package com.storeflow.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.storeflow.dto.EmployeeAttendanceSummaryResponse;
import com.storeflow.dto.InventorySummaryResponse;
import com.storeflow.dto.SalesPurchaseSummaryResponse;
import com.storeflow.repository.AttendanceRepository;
import com.storeflow.repository.EmployeeRepository;
import com.storeflow.repository.InventoryRepository;
import com.storeflow.repository.LeaveRequestRepository;
import com.storeflow.repository.PurchaseRepository;
import com.storeflow.repository.SalesRepository;

@Service
public class DashboardService {

    private final SalesRepository salesRepository;
    private final PurchaseRepository purchaseRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final InventoryRepository inventoryRepository;

    public DashboardService(
            SalesRepository salesRepository,
            PurchaseRepository purchaseRepository,
            EmployeeRepository employeeRepository,
            AttendanceRepository attendanceRepository,
            LeaveRequestRepository leaveRequestRepository,
            InventoryRepository inventoryRepository) {

        this.salesRepository = salesRepository;
        this.purchaseRepository = purchaseRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.inventoryRepository = inventoryRepository;
    }

    // =========================
    // SALES & PURCHASE SUMMARY
    // =========================
    public SalesPurchaseSummaryResponse getSalesPurchaseSummary() {

        BigDecimal totalSales =
                salesRepository.getTotalSalesAmount();

        BigDecimal totalPurchases =
                purchaseRepository.getTotalPurchaseAmount();

        if (totalSales == null) {
            totalSales = BigDecimal.ZERO;
        }

        if (totalPurchases == null) {
            totalPurchases = BigDecimal.ZERO;
        }

        BigDecimal difference =
                totalSales.subtract(totalPurchases);

        return new SalesPurchaseSummaryResponse(
                totalSales,
                totalPurchases,
                difference
        );
    }

    // =========================
    // EMPLOYEE & ATTENDANCE SUMMARY
    // =========================
    public EmployeeAttendanceSummaryResponse getEmployeeAttendanceSummary() {

        LocalDate today = LocalDate.now();

        long totalEmployees =
                employeeRepository.count();

        long presentToday =
                attendanceRepository.countPresentByDate(today);

        long absentToday =
                attendanceRepository.countAbsentByDate(today);

        long onLeaveToday =
                leaveRequestRepository.countApprovedLeaveByDate(today);

        return new EmployeeAttendanceSummaryResponse(
                totalEmployees,
                presentToday,
                absentToday,
                onLeaveToday
        );
    }

    // =========================
    // INVENTORY SUMMARY
    // =========================
    public InventorySummaryResponse getInventorySummary() {

        long totalInventoryItems =
                inventoryRepository.count();

        long lowStockItems =
                inventoryRepository.countLowStockItems();

        return new InventorySummaryResponse(
                totalInventoryItems,
                lowStockItems
        );
    }
}