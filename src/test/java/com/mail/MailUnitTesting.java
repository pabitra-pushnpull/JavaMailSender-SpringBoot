package com.mail;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mail.service.SchedulerService;


@SpringBootTest
public class MailUnitTesting {

//	@Autowired
//	DemoMailSenderService mailSenderService;
//	
//	
//	@Test
//	void testing() {
//		
//		mailSenderService.sendMail("krushana14517@gmail.com",
//				"Just Testing Java Mail Sender !",
//				"I am Pabitra Panad and purchased a Flight Ticket on 7th April 2026 for tour"
//				+ " my village and Flight is on 13th April 2026 before Sankranti and I'm going to"
//				+ " see the Sankranti and will go Puri and also have a Picnic with my family to "
//				+ "Famous Shiv Temple in Odisha and will attend lot of Events.");
//	}
	
	@Autowired
	SchedulerService schedulerService;
	
	@Test
	void testing() {
		
		schedulerService.sendMailScheduler();
		
	}
	
	
	
	
	
	
	
	
	
	
}
