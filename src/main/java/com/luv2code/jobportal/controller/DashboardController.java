package com.luv2code.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String showDashboard() {
        // 👇 This returns the name of your JSP file
        // Example: dashboard.jsp inside /WEB-INF/views/
        return "dashboard";
    }
}
