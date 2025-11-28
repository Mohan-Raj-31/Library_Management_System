package com.example.library_manage_sys.controller;



import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Set;

@Controller
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500","http://localhost:63342"})
public class PageController {
    @GetMapping("/login")
    public String loginPage() {
        return "redirect:/login.html";
    }

    @GetMapping("/role-redirect")
    public void redirectAfterLogin(HttpServletResponse response, Authentication authentication) throws IOException {
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

        if (roles.contains("ROLE_LIBRARIAN")) {
            response.sendRedirect("/librariandashboard.html");
        } else if (roles.contains("ROLE_USER")) {
            response.sendRedirect("/userdashboard.html");
        } else {
            response.sendRedirect("/login?error=true");
        }
    }
}

