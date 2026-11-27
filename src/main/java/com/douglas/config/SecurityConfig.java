package com.douglas.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final DataSource dataSource;

    public SecurityConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((authz) -> authz
                .requestMatchers(
                        "/",
                        "/home/login",
                        "/login",
                        "/cadastro",
                        "/cadastro/cadastrar",
                        "/css/**",
                        "/js/**",
                        "/imagens/**")
                .permitAll() // Permite acesso a determinados locais
                .anyRequest().authenticated() // Protege todas as outras rotas
        )
                .formLogin(form -> form
                        .loginPage("/home/login")
                        .loginProcessingUrl("/login") // Define a página de login customizada
                        .defaultSuccessUrl("/Inicio", true) // Redireciona após login bem-sucedido
                        .permitAll())
                .logout(logout -> logout
                        .permitAll())
                .userDetailsService(users(dataSource));

        
        return http.build();
    }

   

    @Bean
    public UserDetailsManager users(DataSource dataSource) {
        JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
        // UserDetails u =
        // User.builder().username("user").password(passwordEncoder().encode("1234")).roles("USER").build();
        // users.createUser(u);
        return users;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
/* User.builder().username("user").password("teste").roles("USER").build(); */

// -------------------------------------------executa isso no banco de dados
// para gerar as tabelas do
// loggin----------------------------------------------------//
// use controlefinanceiro;

// CREATE TABLE users (
// username VARCHAR(50) NOT NULL PRIMARY KEY,
// password VARCHAR(500) NOT NULL,
// enabled BOOLEAN NOT NULL
// ) COLLATE='utf8mb4_general_ci';

// CREATE TABLE authorities (
// username VARCHAR(50) NOT NULL,
// authority VARCHAR(50) NOT NULL,
// CONSTRAINT fk_authorities_users FOREIGN KEY(username) REFERENCES
// users(username)
// ) COLLATE='utf8mb4_general_ci';

// CREATE UNIQUE INDEX ix_auth_username ON authorities (username, authority);
// ----------------------------------------------------------------------------------------------------------------------//