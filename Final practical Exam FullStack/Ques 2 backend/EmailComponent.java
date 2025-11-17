package com.example.demo.component;

import org.springframework.stereotype.Component;

@Component   // Generic bean for dependency injection
public class EmailComponent {

    public void sendWelcomeEmail(String email) {
        System.out.println("Sending welcome email to: " + email);
    }
}
