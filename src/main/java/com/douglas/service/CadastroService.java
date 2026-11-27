package com.douglas.service;

import java.time.LocalDate;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.douglas.DTO.UserDTO;
import com.douglas.enums.ActiveType;
import com.douglas.model.FixedIncomeModel;
import com.douglas.model.UserModel;
import com.douglas.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class CadastroService {

    private final UserRepository usuarioRepository;

    private final UserDetailsManager userDetailsManager;

    private final PasswordEncoder passwordEncoder;

    CadastroService(UserRepository usuarioRepository, UserDetailsManager userDetailsManager, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.userDetailsManager = userDetailsManager;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public ModelAndView inserirUsuario(UserDTO usuarioDTO, String senha, String confirmaSenha) {

        String encodePassword = passwordEncoder.encode(senha); // aqui precisa ser feito uma alteracao para a senha ser verificada
                                                               

        UserDetails newUser = User.builder()
                .username(usuarioDTO.getName())
                .password(encodePassword)
                .roles("USER")
                .build();

        userDetailsManager.createUser(newUser);

        UserModel user = new UserModel();

        user.setName(usuarioDTO.getName());
        user.setRgCpfCnpj(usuarioDTO.getRgCpfCnpj());
        user.setUser(usuarioDTO.getUser());
        user.setRegistrationDate(LocalDate.now());
        user.setDeactivationDate(LocalDate.now());
        user.setEmail(usuarioDTO.getEmail());

        FixedIncomeModel fixedIncome = new FixedIncomeModel();
        fixedIncome.setIncome(usuarioDTO.getFixedIncome());
        fixedIncome.setStartDate(LocalDate.now());
        fixedIncome.setActive(ActiveType.Y);

        user.getFixedIncome().add(fixedIncome);
        fixedIncome.setUser(user);

        usuarioRepository.save(user);

        return new ModelAndView("redirect:/home");
    }

    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
