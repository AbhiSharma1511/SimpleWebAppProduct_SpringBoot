package org.spring.simplewebapp.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home(){
        return "home.html";
    }

    @RequestMapping("/about")
    @ResponseBody
    public String about(){
        return "This is the about page";
    }
}

//@RestController
//public class HomeController {
//
//    @RequestMapping("/")
//    public String home(){
//        return "Hello World!!";
//    }
//}
