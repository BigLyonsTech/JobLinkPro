package com.niit.joblink.controller;

import com.niit.joblink.model.Job;
import com.niit.joblink.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class AuthController {

    private final JobService jobService;

    public AuthController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        if (jobService.authenticate(username, password)) {
            return "redirect:/dashboard";
        }
        return "redirect:/?error=true";
    }

    @GetMapping("/dashboard")
    public String showDashboardPage(Model model) {
        List<Job> liveJobs = jobService.getAllJobs();
        model.addAttribute("jobs", liveJobs);
        return "dashboard";
    }
}