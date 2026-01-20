package com.sneha.mvc_crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sneha.mvc_crud.entity.Employee;
import com.sneha.mvc_crud.service.IEmployee;

@Controller 
public class EmployeeController {
	private IEmployee service;
	
	@Autowired
	EmployeeController(IEmployee service){
		this.service=service;
	} 
	
	@RequestMapping("/list-employee")
	public String findAll(Model model) {
		List<Employee> list=service.findAll();
		model.addAttribute("employees",list);
		return "list-employee";
	}
	
	@RequestMapping("/showForm")
	public String showForm(Model model) {
		model.addAttribute("employees",new Employee());
		return "form-employee";
	}
	
	@RequestMapping("/save")
	public String save(@ModelAttribute("employees")Employee e) {
		service.save(e);
		return "redirect:/list-employee";
	}
	
	@RequestMapping("/update")
	public String update(@RequestParam("id")Integer id,Model model) {
		Employee e=service.findById(id);
		model.addAttribute("employees",e);
		return "form-employee";
	}
	
	@RequestMapping("/delete")
	public String deleteById(@RequestParam("id") Integer id) {
		service.deleteByid(id);
		return "redirect:/list-employee";
		
	}
	
}
