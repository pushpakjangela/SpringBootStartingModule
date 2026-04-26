package com.example.Module1.impl;

import com.example.Module1.SendData;
import org.springframework.stereotype.Component;

@Component
public class SendNotificationData implements SendData {
    @Override
    public void sendData(){
        System.out.println("sending data to notification service");
    }

}
