package com.example.demo.controller;

import com.example.demo.service.FlowerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/admin")

public class LoginController {
    private final FlowerService flowerService;

    public LoginController(FlowerService flowerService) {
        this.flowerService = flowerService;
    }

    @GetMapping("/login")
    public String showLoginWindow(Model model) {
        return "admin-login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username, @RequestParam("password") String password, HttpSession session, Model model) {
        if (flowerService.checkPassword(username, password)) {
            session.setAttribute("admin", true);
            return "redirect:/admin/flowers";
        }

        model.addAttribute("error", "Wrong username or password");
        return "admin-login";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/shop";
    }
}
