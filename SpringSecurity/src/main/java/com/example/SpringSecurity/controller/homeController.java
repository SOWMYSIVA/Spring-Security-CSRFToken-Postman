package com.example.SpringSecurity.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class homeController {

    @GetMapping("/books")
    public String home(HttpServletRequest request)
    {
        return "sessionID: "+request.getSession().getId();
    }

    @GetMapping("/about")
    public String About()

    {
        return "about";
    }
}
