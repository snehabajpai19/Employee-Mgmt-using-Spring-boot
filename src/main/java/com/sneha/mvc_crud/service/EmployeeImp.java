package com.sneha.mvc_crud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sneha.mvc_crud.dao.EmployeeRepo;
import com.sneha.mvc_crud.entity.Employee;

@Service
public class EmployeeImp implements IEmployee{
	
	private EmployeeRepo repo;
	@Autowired
	EmployeeImp(EmployeeRepo repo){
		this.repo=repo;
	}

	@Override
	public List<Employee> findAll() {
		// TODO Auto-generated method stub
		return repo.findAllByOrderByLastNameAsc();
	}

	@Override
	public Employee findById(Integer id) {
		// TODO Auto-generated method stub
		Optional<Employee> result=repo.findById(id);
		return result.get();
	}

	@Override
	public Employee save(Employee e) {
		// TODO Auto-generated method stub
		return repo.save(e);
	}

	@Override
	public void deleteByid(Integer id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
		
	}

	

}
