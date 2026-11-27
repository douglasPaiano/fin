package com.douglas.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.douglas.model.BillModel;
import com.douglas.model.UserModel;
import com.douglas.model.VariableIncomeModel;

public interface VariableIncomeRepository extends JpaRepository<VariableIncomeModel, Integer> {

    List<VariableIncomeModel> findByUser_id(UserModel user);

    List<VariableIncomeModel> findByUser(UserModel user);

    @Query("""
                SELECT COALESCE(SUM(f.value), 0)
                FROM VariableIncomeModel f
                WHERE f.user.id = :userId
                AND f.registrationDate  BETWEEN :startDate AND :endDate
            """)
    BigDecimal sumValueByUserIdAndFiscalPeriod(
            @Param("userId") Integer userId,
            @Param("startDate") LocalDate starDate,
            @Param("endDate") LocalDate enDate);

    @Query("""
                SELECT f
                FROM VariableIncomeModel f
                WHERE f.user.id = :userId
                AND f.registrationDate BETWEEN :startDate AND :endDate
            """)
    List<BillModel> findVariableIncomeFiscalDate(
            @Param("userId") Integer userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);

}
