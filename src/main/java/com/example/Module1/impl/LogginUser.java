package com.example.Module1.impl;

import com.example.Module1.LogginService;
import com.example.Module1.NotificationService;
import jakarta.annotation.Priority;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("logginUser")
public class LogginUser implements NotificationService {
    @Override
    public void send() {
        System.out.println("User logged in");
    }
}
