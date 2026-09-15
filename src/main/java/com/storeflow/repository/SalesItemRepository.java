package com.storeflow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.storeflow.entity.SalesItem;

@Repository
public interface SalesItemRepository extends JpaRepository<SalesItem, Integer> {

    @Query("SELECT s.productId, SUM(s.quantity) " +
           "FROM SalesItem s " +
           "GROUP BY s.productId " +
           "ORDER BY SUM(s.quantity) DESC")
    List<Object[]> getBestSellingProducts();
}