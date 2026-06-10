package com.niit.joblink.service;

import com.niit.joblink.model.Job;
import com.niit.joblink.model.User;
import com.niit.joblink.repository.JobRepository;
import com.niit.joblink.repository.UserRepository;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public JobService(JobRepository jobRepository, UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void seedDatabase() {
        if (userRepository.count() == 0) {
            userRepository.save(new User("admin@joblink.com", "admin123"));
        }
        if (jobRepository.count() == 0) {
            jobRepository.save(new Job("Senior Java Architect", "CypressWorks", "Lagos, NG", "₦1,200,000/mo"));
            jobRepository.save(new Job("Backend Engineer (Spring Boot)", "Majux AI", "Ikeja, NG", "₦850,000/mo"));
            jobRepository.save(new Job("Fullstack Developer", "FinTech Core", "Remote / Victoria Island", "₦1,500,000/mo"));
        }
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public boolean authenticate(String username, String password) {
        return userRepository.findByUsername(username)
                .map(user -> user.getPassword().equals(password))
                .orElse(false);
    }
}