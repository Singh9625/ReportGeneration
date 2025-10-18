package com.example.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Customer;

public interface CustRepository extends JpaRepository<Customer, Long> {

	Customer getCustByCnameAndDepartment(String name,String department);

}
