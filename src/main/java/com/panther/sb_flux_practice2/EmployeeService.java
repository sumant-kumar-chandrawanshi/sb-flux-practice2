package com.panther.sb_flux_practice2;

import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public interface EmployeeService {
	public Flux<Employee> getAll();
	public Mono<Employee> getById(Long id);
	public Flux<Employee> getByName(String name);
	public Mono<Employee> add(Employee emp); 
	
	
}
