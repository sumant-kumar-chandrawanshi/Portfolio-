package com.sumant.protfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import ch.qos.logback.core.model.Model;

@Controller
public class ProtfolioController {
    @GetMapping("/")
    public String home() {
       
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        
        return "about";
    }

    @GetMapping("/projects")
    public String projects() {
        return "projects";
    }
}
