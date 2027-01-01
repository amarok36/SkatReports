package com.amarok36.SkatReports.rest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String root() {
        return "forward:/html/index.html";
    }

    @GetMapping("/login")
    public String login() {
        return "forward:/html/login.html";
    }

    @GetMapping("/register")
    public String register() {
        return "forward:/html/register.html";
    }

    @GetMapping("/admin")
    public String admin() {
        return "forward:/html/admin.html";
    }

    @GetMapping("/report_templates")
    public String report_templates() { return "forward:/html/report_templates.html"; }
}
