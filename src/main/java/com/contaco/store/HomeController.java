package com.contaco.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @Value("${my.name}")
    public String myName;
    
    @RequestMapping("/")
    public String index() {
        System.out.println("My name is: " + myName);
        return "index.html";
    }
}
