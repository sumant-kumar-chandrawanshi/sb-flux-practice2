package com.panther.sb_flux_practice2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EmployeeServiceImp implements EmployeeService{
	@Autowired
	EmployeeRepository empRepo;
	
	@Override
	public Flux<Employee> getAll(){
		return empRepo.findAll();
	}
	
	@Override
	public Mono<Employee> getById(Long id){
		return empRepo.findById(id);
	}
	
	@Override
	public Flux<Employee> getByName(String name){
		return empRepo.findByName(name);
	}
	
	@Override 
	public Mono<Employee> add(Employee emp) {
		return empRepo.save(emp);
	}
	

}
