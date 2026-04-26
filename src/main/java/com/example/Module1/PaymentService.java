package com.example.Module1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

public class PaymentService {


    public void pay(){
        System.out.println("paying....");
    }

    @PostConstruct
    public void afterInitiation(){
        System.out.println("after initialization");
    }
    @PreDestroy
    public void beforeDestroy(){
        System.out.println("before destroy");
    }
}

