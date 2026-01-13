package com.example.task1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    // ✅ TASK 1: @ResponseBody + HTTP response
    @GetMapping("/api/hello")
    @ResponseBody
    public String helloApi() {
        return "Hello Spring!";
    }

    // ✅ TASK 1: MVC + Thymeleaf
    @GetMapping("/greeting")
    public String greeting(Model model) {
        model.addAttribute("message", "Hello Vistula!");
        return "greeting";
    }
}
