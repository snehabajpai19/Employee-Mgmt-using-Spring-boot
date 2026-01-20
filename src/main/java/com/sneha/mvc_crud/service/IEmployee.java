package com.sneha.mvc_crud.service;

import java.util.List;

import com.sneha.mvc_crud.entity.Employee;

public interface IEmployee {
	public List<Employee> findAll();
	public Employee findById(Integer id);
	public Employee save(Employee e);
	public void deleteByid(Integer id);

}
