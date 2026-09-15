package com.storeflow.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.storeflow.entity.LeaveRequest;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> {

    @Query("SELECT COUNT(l) FROM LeaveRequest l " +
           "WHERE l.status = 'APPROVED' " +
           "AND l.startDate <= :date " +
           "AND l.endDate >= :date")
    long countApprovedLeaveByDate(@Param("date") LocalDate date);
}