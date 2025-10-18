package in.ashokit.Rest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.Models.Customer;
import in.ashokit.Services.CustomerService;

@RestController
public class CustomerRestController {
	@Autowired
	private CustomerService custService;
	@PostMapping("/")
	public ResponseEntity<String> addCust(@RequestBody Customer cust) {
		custService.addCustomer(cust);
		return new ResponseEntity<>("added Successfully",HttpStatus.OK);
	}
	@GetMapping("/customer/{cid}")
	public ResponseEntity<Customer> getCustById(@PathVariable Integer cid){
	Optional<Customer> cust=	custService.getCustomerById(cid);
	return cust.map(customer -> new ResponseEntity<>(customer, HttpStatus.OK))
            .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
	
	}
	@GetMapping("/customers")
	public ResponseEntity<List<Customer>> getAllCust(){
	List<Customer> customers=	custService.getAllCustomer();
	return new ResponseEntity<>(customers,HttpStatus.OK);
	}
	@PutMapping("/getcustomer/{cid}")
	public ResponseEntity<?> updateCustomerById(@PathVariable Integer cid,@RequestBody Customer cust){
	Optional<Customer> customer=	custService.getCustomerById(cid);
	if(customer.isPresent()) {
	Customer cust1=	customer.get();
	cust1.setCname(cust.getCname());
	cust1.setCity(cust.getCity());
	cust1.setEmail(cust.getEmail());
	custService.addCustomer(cust1);
	return new ResponseEntity<>(cust1,HttpStatus.OK);
	
	}
	else {
		return new ResponseEntity<>("please inter correct id to update the record",HttpStatus.NOT_FOUND);
	}
	}
	@DeleteMapping("/delCustomer/{cid}")
	public ResponseEntity<?> deleteById(@PathVariable Integer cid){
		if(custService.getCustomerById(cid).isPresent()) {
		String msg=custService.deleteById(cid);
		return new ResponseEntity<>(msg,HttpStatus.NO_CONTENT);
		}
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
}
