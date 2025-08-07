package org.spring.simplewebapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    public  LoginController(){
    }
    @RequestMapping("/login")
    public String login(){
        return "login";
    }

}
