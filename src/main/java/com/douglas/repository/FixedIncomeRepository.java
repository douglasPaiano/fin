package com.douglas.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.douglas.enums.ActiveType;
import com.douglas.model.FixedIncomeModel;
import com.douglas.model.UserModel;

public interface FixedIncomeRepository extends JpaRepository<FixedIncomeModel, Integer> {

    List<FixedIncomeModel> findByUserAndActive(UserModel user, ActiveType state);

    @Query("""
        SElECT COALESCE(SUM(f.income),0)
        FROM FixedIncomeModel f
        WHERE f.user.id = :userId
        AND f.active = :activeType
    """)
    BigDecimal sumFixedIncomeForUserAndActiveType(@Param("userId") Integer userId,@Param("activeType") ActiveType activeType);
    
} 
