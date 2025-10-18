package com.example.demo.Service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Entity.Customer;
import com.example.demo.Repo.CustRepository;

@Service
public class CustomerService {
	
	private CustRepository custrepo;
	
	public CustomerService(CustRepository custrepository){
		this.custrepo=custrepository;
	}
	
	public void addCustomer(Customer cust) {
		custrepo.save(cust);
	}
	
	public Customer getCust(Long id) {
	return	custrepo.getById(id);
	}

	public Customer getCustByNameAndDepartment(String name,String department) {
		
	Customer cust=	custrepo.getCustByCnameAndDepartment(name,department);
	return cust;
	}

	public Customer deleteCustomer(Long id) {
		// TODO Auto-generated method 
		Customer cust= custrepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
	 custrepo.deleteById(id);
	return cust;
		
	}
}
