package com.storeflow.dto;

public class InventorySummaryResponse {

    private long totalInventoryItems;
    private long lowStockItems;

    public InventorySummaryResponse() {
    }

    public InventorySummaryResponse(
            long totalInventoryItems,
            long lowStockItems) {

        this.totalInventoryItems = totalInventoryItems;
        this.lowStockItems = lowStockItems;
    }

    public long getTotalInventoryItems() {
        return totalInventoryItems;
    }

    public void setTotalInventoryItems(long totalInventoryItems) {
        this.totalInventoryItems = totalInventoryItems;
    }

    public long getLowStockItems() {
        return lowStockItems;
    }

    public void setLowStockItems(long lowStockItems) {
        this.lowStockItems = lowStockItems;
    }
}