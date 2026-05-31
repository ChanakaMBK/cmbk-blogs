package com.app.cmbk.sso.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class AuthenticationController {

    @GetMapping("/")
    public String home() {
        return "Hello Welcome Chanaka MBK!!";
    }

    @GetMapping("/user")
    public Principal login(Principal user) {
        return user;
    }
}