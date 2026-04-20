package com.example.hn_cntt1_quangduymanh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String redirectToGadgetList() {
        return "redirect:/gadgets";
    }
}

