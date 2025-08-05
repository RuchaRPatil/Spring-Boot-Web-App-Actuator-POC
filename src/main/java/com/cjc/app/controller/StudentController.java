package com.cjc.app.controller;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StudentController {
	@RequestMapping (value = "/student")
	public String StudentMsg()
	{
		System.out.println("Inside Student Controller");
		return "student";
	}

}
