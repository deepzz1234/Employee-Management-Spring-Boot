package com.ems.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@Controller
public class EmployeeController {

	private EmployeeService service;

	public EmployeeController(EmployeeService service) {
		super();
		this.service = service;
	}
	@RequestMapping("/")
	public ModelAndView home() {
		return new ModelAndView("index.jsp");
	}
	@RequestMapping("/saveemployee")
	public ModelAndView saveEmployee(@ModelAttribute Employee employee) {
		Employee obj = service.saveEmployee(employee);
		ModelAndView mv = new ModelAndView("register.jsp");
		if(obj !=null) {
			mv.addObject("status","Registered Successfully...");
		}else {
			mv.addObject("status","Registration failed....");
		}
		return mv;
		
	}
}
