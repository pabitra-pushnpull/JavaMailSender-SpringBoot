package com.mail.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service
public class SchedulerService {

	
	@Autowired
	JavaMailSender mailSender;
	
//	@Scheduled(cron = "* * * * * *")
	@Scheduled(fixedRate = 1000)
	public void sendMailScheduler() {
		
		try {
			
			System.out.println("--------------------------------------           --------------------------------------------        ----------");
			System.out.println(LocalDateTime.now() + " START");
			
			SimpleMailMessage mail = new SimpleMailMessage();
			mail.setTo("krushana14517@gmail.com","pabitrapanad1025.learn@gmail.com","krushnamahajan273@gmail.com");
			mail.setSubject("Just Testing Java Mail Sender " + LocalDateTime.now());
			
			mail.setText("I am Pabitra Panad and purchased a Flight Ticket on 7th April 2026 for tour"
					+ " my village and Flight is on 13th April 2026 before Sankranti and I'm going to"
					+ " see the Sankranti and will go Puri and also have a Picnic with my family to "
					+ "Famous Shiv Temple in Odisha and will attend lot of Events.");
			
			mail.setFrom("pabitrapanad05@gmail.com");
			mailSender.send(mail);
			
			System.out.println(LocalDateTime.now() + " END\n\n\n\n\n\n\n");
			
		} catch (Exception e) {
			System.out.println(e);
		}
		
	}

	
}
