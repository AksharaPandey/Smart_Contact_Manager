package com.scm.scm20.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {

    @RequestMapping({"/", "/home"})
    public String home(Model model) {
        System.out.println("home page handler");
        model.addAttribute("title", "Home - Smart Contact Manager");
        model.addAttribute("subtitle", "Smart Contact Manager is a web application for managing your contacts.");
        model.addAttribute("github", "https://www.github.com/aksharapandey");
        return "home";
    }

    // about route
    @RequestMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("isLogin", true);
        System.out.println("About page loading");
        return "about";
    }

    // services route
    @RequestMapping("/services")
    public String servicePage() {
        System.out.println("services page loading");
        return "services";
    }

}
