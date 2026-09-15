package com.storeflow.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.storeflow.entity.Attendance;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {

    @Query("SELECT COUNT(a) FROM Attendance a " +
           "WHERE a.attendanceDate = :date " +
           "AND a.status = 'PRESENT'")
    long countPresentByDate(@Param("date") LocalDate date);

    @Query("SELECT COUNT(a) FROM Attendance a " +
           "WHERE a.attendanceDate = :date " +
           "AND a.status = 'ABSENT'")
    long countAbsentByDate(@Param("date") LocalDate date);
}