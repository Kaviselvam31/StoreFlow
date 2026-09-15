package com.storeflow.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.storeflow.entity.Inventory;
import com.storeflow.service.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // =========================
    // SAVE
    // =========================
    @PostMapping
    public Inventory saveInventory(@RequestBody Inventory inventory) {
        return inventoryService.saveInventory(inventory);
    }

    // =========================
    // GET ALL
    // =========================
    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    // =========================
    // LOW STOCK
    // =========================
    @GetMapping("/low-stock")
    public List<Inventory> getLowStockInventory() {
        return inventoryService.getLowStockInventory();
    }

    // =========================
    // GET BY ID
    // =========================
    @GetMapping("/{id}")
    public Optional<Inventory> getInventoryById(
            @PathVariable int id) {
        return inventoryService.getInventoryById(id);
    }

    // =========================
    // UPDATE
    // =========================
    @PutMapping("/{id}")
    public Inventory updateInventory(
            @PathVariable int id,
            @RequestBody Inventory inventory) {
        return inventoryService.updateInventory(id, inventory);
    }

    // =========================
    // DELETE
    // =========================
    @DeleteMapping("/{id}")
    public String deleteInventory(@PathVariable int id) {
        return inventoryService.deleteInventory(id);
    }
}