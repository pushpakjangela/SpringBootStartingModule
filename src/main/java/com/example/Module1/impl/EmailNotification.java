package com.example.Module1.impl;

import com.example.Module1.LogginService;
import com.example.Module1.NotificationService;
import com.example.Module1.SendData;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
@Qualifier("emailNoti")
//@ConditionalOnProperty(name = "notification.type",havingValue = "email")
public class EmailNotification implements NotificationService {

    @Override
    public void send() {
        System.out.println("Email sent");
    }
}
