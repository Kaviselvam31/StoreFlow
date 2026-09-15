package com.storeflow.dto;

import java.math.BigDecimal;

public class SalesPurchaseSummaryResponse {

    private BigDecimal totalSales;
    private BigDecimal totalPurchases;
    private BigDecimal difference;

    public SalesPurchaseSummaryResponse() {
    }

    public SalesPurchaseSummaryResponse(
            BigDecimal totalSales,
            BigDecimal totalPurchases,
            BigDecimal difference) {

        this.totalSales = totalSales;
        this.totalPurchases = totalPurchases;
        this.difference = difference;
    }

    public BigDecimal getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(BigDecimal totalSales) {
        this.totalSales = totalSales;
    }

    public BigDecimal getTotalPurchases() {
        return totalPurchases;
    }

    public void setTotalPurchases(BigDecimal totalPurchases) {
        this.totalPurchases = totalPurchases;
    }

    public BigDecimal getDifference() {
        return difference;
    }

    public void setDifference(BigDecimal difference) {
        this.difference = difference;
    }
}