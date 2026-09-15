package com.storeflow.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.storeflow.dto.BranchSalesResponse;
import com.storeflow.entity.Sales;
import com.storeflow.repository.SalesRepository;

@Service
public class SalesService {

    private final SalesRepository salesRepository;

    public SalesService(SalesRepository salesRepository) {
        this.salesRepository = salesRepository;
    }

    // =========================
    // SAVE
    // =========================
    public Sales saveSale(Sales sales) {
        return salesRepository.save(sales);
    }

    // =========================
    // GET ALL
    // =========================
    public List<Sales> getAllSales() {
        return salesRepository.findAll();
    }

    // =========================
    // GET BY ID
    // =========================
    public Optional<Sales> getSaleById(int id) {
        return salesRepository.findById(id);
    }

    // =========================
    // UPDATE
    // =========================
    public Sales updateSale(int id, Sales sales) {

        Sales existingSale = salesRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Sale Not Found"));

        existingSale.setCustomerId(
                sales.getCustomerId());

        existingSale.setBranchId(
                sales.getBranchId());

        existingSale.setEmployeeId(
                sales.getEmployeeId());

        existingSale.setSaleDate(
                sales.getSaleDate());

        existingSale.setTotalAmount(
                sales.getTotalAmount());

        existingSale.setPaymentMethod(
                sales.getPaymentMethod());

        existingSale.setOfferDiscount(
                sales.getOfferDiscount());

        existingSale.setFinalAmount(
                sales.getFinalAmount());

        return salesRepository.save(existingSale);
    }

    // =========================
    // DELETE
    // =========================
    public String deleteSale(int id) {

        if (salesRepository.existsById(id)) {

            salesRepository.deleteById(id);

            return "Sale Deleted Successfully";
        }

        return "Sale Not Found";
    }

    // =========================
    // BRANCH-WISE SALES
    // =========================
    public List<BranchSalesResponse> getBranchWiseSales() {

        List<Object[]> results =
                salesRepository.getBranchWiseSales();

        return results.stream()
                .map(row -> new BranchSalesResponse(
                        ((Number) row[0]).intValue(),
                        (BigDecimal) row[1]
                ))
                .toList();
    }

    // =========================
    // HIGHEST-SELLING BRANCH
    // =========================
    public Object[] getHighestSellingBranch() {

        List<Object[]> results =
                salesRepository.getHighestSellingBranch();

        if (results.isEmpty()) {
            return null;
        }

        return results.get(0);
    }

    // =========================
    // DAILY SALES
    // =========================
    public BigDecimal getDailySales(LocalDate date) {

        BigDecimal totalSales =
                salesRepository.getDailySales(date);

        if (totalSales == null) {
            return BigDecimal.ZERO;
        }

        return totalSales;
    }
    public BigDecimal getMonthlySales(int year, int month) {

    BigDecimal totalSales =
            salesRepository.getMonthlySales(year, month);

    if (totalSales == null) {
        return BigDecimal.ZERO;
    }

    return totalSales;
}
}