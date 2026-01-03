package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.CollageStudentServiceImpl;
import com.example.demo.Service.StudentService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class StudentController {
	
	@Autowired
	StudentService CollagestudentserviceImpl;

	@GetMapping("send")
	public ResponseEntity reminder() throws InterruptedException {
		
		 String msg=CollagestudentserviceImpl.reminder();
		
		return new ResponseEntity(msg,HttpStatus.OK);	
		
	}
	

}
