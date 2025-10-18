package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Customer;
import com.example.demo.Service.CustomerService;

@RestController 
public class CustomerController {
	@Autowired
	private CustomerService custService;
	@PostMapping("/addCust")
	public ResponseEntity<String> addCustomer(@RequestBody Customer cust) {
		custService.addCustomer(cust);
		return new ResponseEntity("Details Saved",HttpStatus.CREATED);
	}
	@GetMapping("/customer/{cid}")
	public ResponseEntity<Customer> getCustomer(@PathVariable("cid") Long id){
	Customer cust=	custService.getCust(id);
	return new ResponseEntity(cust,HttpStatus.FOUND);
	}
	@GetMapping("/cust")
	public ResponseEntity<Customer> getCustomerByName(@RequestParam String name,@RequestParam String department ){
	Customer cust=	custService.getCustByNameAndDepartment(name,department);
		return new ResponseEntity(cust,HttpStatus.FOUND);
	}
	@DeleteMapping("/cust/{cid}")
	public ResponseEntity<Customer> deleteCustomer(@PathVariable("cid") Long id){
		Customer cust=custService.deleteCustomer(id);
		return new ResponseEntity(cust,HttpStatus.ACCEPTED);
		
	}
	
}
