package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class CollageStudentServiceImpl implements StudentService {
	
	@Autowired
	Emailutil emailutil;

	@Override
	public String reminder() throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		System.out.println(Thread.currentThread().getName());
		
		List<String> emaillist=new ArrayList<>();
		               emaillist.add("john1@gmail.com");
		               emaillist.add("john2@gmail.com");
		               emaillist.add("john3@gmail.com");
		               	
		               
		               emailutil.sendEmail(emaillist);
		
		return "inprogress";
	}

}
