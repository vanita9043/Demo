package com.example.demo.Service;

import java.awt.List;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class Emailutil {
	
	@Async
public void	 sendEmail(java.util.List<String> listEmail) throws InterruptedException {
	
	
	
	
	for(String email:listEmail) {
		
		Thread.sleep(1000);
		
		System.out.println("email sending");
		
	}
	
}

}
