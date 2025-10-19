package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/admin/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // clear session
        return "redirect:/login?logout"; // redirect to login after logout
    }
}
