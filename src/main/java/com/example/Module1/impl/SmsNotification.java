package com.example.Module1.impl;

import com.example.Module1.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
@Component
@Qualifier("smsNoti")
//@ConditionalOnProperty(name = "notification.type",havingValue = "sms")
public class SmsNotification implements NotificationService {

    @Override
    public void send() {
        System.out.println("Sms sent");
    }
}
