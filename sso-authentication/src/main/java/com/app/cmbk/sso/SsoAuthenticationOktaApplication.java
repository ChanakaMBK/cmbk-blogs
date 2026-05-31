package com.app.cmbk.sso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@EnableWebSecurity
public class SsoAuthenticationOktaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SsoAuthenticationOktaApplication.class, args);
    }

}
