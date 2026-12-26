package com.sever.sanal_gunluk;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(istek -> istek.anyRequest().permitAll())
            .formLogin(form -> form
                .loginPage("/giris")
                .defaultSuccessUrl("/", true)
                .permitAll())
            .logout(cikis -> cikis.logoutSuccessUrl("/"));
        return http.build();
    }
}