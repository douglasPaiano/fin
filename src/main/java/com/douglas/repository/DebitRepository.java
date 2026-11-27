package com.douglas.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.douglas.enums.CompraType;
import com.douglas.model.DebitModel;


public interface DebitRepository extends JpaRepository<DebitModel,Integer> {

    List<DebitModel> findByBuyType(CompraType buyType);
    
    @Query("""
                SELECT COALESCE(SUM(f.value), 0)
                FROM DebitModel f
                WHERE f.user.id = :userId
                AND f.buyType = :buyType
                AND f.buyDate BETWEEN :startDate AND :endDate
            """)
    BigDecimal sumOwnExpenseForFiscalPeriod(@Param("userId") Integer userId,@Param("buyType") CompraType buyType,@Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate);

    @Query("""
        
        SELECT f
        FROM DebitModel f
        WHERE f.user.id = :userId
        AND f.buyDate BETWEEN :startDate AND :endDate
    """)
    List<DebitModel> listAllDebitsForFiscalPeriod(@Param("userId") Integer userId,@Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate);

} 

