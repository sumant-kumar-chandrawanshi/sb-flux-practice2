package com.panther.sb_flux_practice2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	@Autowired
	EmployeeService empSer;
	
	@RequestMapping("/all")
	public Flux<Employee> getAlldata(){
		return empSer.getAll();
	}
	
	@RequestMapping("/add")
	public Mono<Employee> addInfo(@RequestBody @Valid Employee emp){
		return empSer.add(emp);
	}
	
	@RequestMapping("/by/{id}")
	public Mono<Employee> searchbyid(@PathVariable Long id){
		return empSer.getById(id);
	}
	
	@RequestMapping("/by/{name}")
	public Flux<Employee> searchByName(@PathVariable String name){
		return empSer.getByName(name);
	}
}
