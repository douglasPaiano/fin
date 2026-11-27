package com.douglas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.douglas.enums.MesFiscalType;
import com.douglas.model.BillModel;

public interface BillRepository extends JpaRepository<BillModel, Integer> {

    List<BillModel> findByUser_id(Integer userId);

    @Query("""
                SELECT f
                FROM BillModel f
                WHERE f.user.id = :userId
                AND f.fiscalMonth = :fiscalMonth
                AND f.fiscalYear = :fiscalYear
            """)
    BillModel findByFiscalDate(
            @Param("userId") Integer userId,
            @Param("fiscalMonth") MesFiscalType fiscalMonth,
            @Param("fiscalYear") Integer fiscalYear);

}