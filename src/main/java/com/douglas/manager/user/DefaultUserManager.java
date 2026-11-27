package com.douglas.manager.user;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.douglas.model.UserModel;
import com.douglas.repository.UserRepository;

@Component
public class DefaultUserManager {

    private final UserRepository userRepository;


    DefaultUserManager(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

   
    public UserModel getLoggedUser() {
       
        return userRepository.findByName(SecurityContextHolder.getContext().getAuthentication().getName()).getFirst();
    }

    public Integer getLoggedUserid() {
       
        return userRepository.findByName(SecurityContextHolder.getContext().getAuthentication().getName()).getFirst().getId();
    }


    
}
