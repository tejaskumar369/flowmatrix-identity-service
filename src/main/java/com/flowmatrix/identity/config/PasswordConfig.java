package com.flowmatrix.identity.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

public void testPassword() {
    String rawPassword = "Test@12345";

    String storedHash = "$2a$10$H9dPndntJyZB3klSrD8Kle3nbD.U9p6Sm868jR3aOPeNIfwHezfDu";

    System.out.println(
        "Password matches: " +
        passwordEncoder().matches(rawPassword, storedHash)
    );
}

}