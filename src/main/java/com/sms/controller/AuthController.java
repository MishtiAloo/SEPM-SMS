package com.sms.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sms.model.Role;
import com.sms.service.DepartmentService;
import com.sms.service.UserService;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/")
    public String root(Principal principal, Authentication auth) {
        if (principal != null) {
            String role = auth.getAuthorities().iterator().next().getAuthority();
            return "ROLE_TEACHER".equals(role) ? "redirect:/teacher/home" : "redirect:/student/home";
        }
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login(Principal principal) {
        if (principal != null) {
            return "redirect:/";
        }
        return "login";
    }

    @GetMapping("/signup")
    public String signupForm(Model model, Principal principal) {
        if (principal != null) {
            return "redirect:/";
        }
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String role,
            @RequestParam Long departmentId,
            RedirectAttributes redirectAttributes) {
        try {
            userService.registerUser(name, email, password, Role.valueOf(role), departmentId);
            return "redirect:/login?registered";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Registration failed. Email may already be in use.");
            return "redirect:/signup";
        }
    }
}
