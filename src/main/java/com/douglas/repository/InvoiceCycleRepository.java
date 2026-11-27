package com.douglas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.douglas.model.InvoiceCycleModel;
import com.douglas.model.UserModel;

public interface InvoiceCycleRepository extends JpaRepository<InvoiceCycleModel, Integer>{

    List<InvoiceCycleModel> findByUser(UserModel user);

    Boolean existsByUser(UserModel user);

    List<InvoiceCycleModel> findByUser_Id(Integer id);
    
} 
