package com.douglas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.douglas.model.UserModel;

public interface UserRepository extends JpaRepository<UserModel, Integer> {

   List<UserModel> findByName(String nome);
}


