package com.example.Module1;

import com.example.Module1.impl.EmailNotification;
import com.example.Module1.impl.SmsNotification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1Application implements CommandLineRunner {


	public static void main(String[] args) {
		SpringApplication.run(Module1Application.class, args);
	}
//	final private NotificationService notificationService;

//	 we can remove the ambiguity bu using the @qualifier, @Primary, @ConditionalOnProperty
//	public Module1Application(@Qualifier("smsNoti") NotificationService notificationService){
//		this.notificationService = notificationService;
//	}

//	public Module1Application(NotificationService notificationService){
//		this.notificationService = notificationService;
//	}

	@Autowired
	Map<String,NotificationService>  notificationServiceMap = new HashMap<>();

	@Autowired
	Map<String,SendData>  sendDataMap = new HashMap<>();


	@Override
	public void run(String... args) throws Exception {
//		notificationService.send();
		for( var notificationSetvice : notificationServiceMap.entrySet()){
			notificationSetvice.getValue().send();
		}

		for (var sendDataMap:sendDataMap.entrySet()){
			sendDataMap.getValue().sendData();
		}
	}
}
