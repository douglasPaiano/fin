package com.douglas.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.douglas.enums.StateType;
import com.douglas.model.FixedExpensesModel;
import com.douglas.model.UserModel;

public interface FixedExpensesRepository extends JpaRepository<FixedExpensesModel, Integer> {

    List<FixedExpensesModel> findByUser(UserModel user);

    List<FixedExpensesModel> findByUser_id(Integer Id);

     @Query("""
                SELECT COALESCE(SUM(f.value), 0)
                FROM FixedExpensesModel f
                WHERE f.user.id = :userId
                AND f.stateType = :state
            """)
    BigDecimal sumValueByUserIdAndStateType(@Param("userId") Integer userId,@Param("state") StateType stateType);
} 
