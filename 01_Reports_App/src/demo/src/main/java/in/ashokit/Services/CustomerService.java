package in.ashokit.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.Models.Customer;
import in.ashokit.Repo.CustomerRepo;

@Service
public class CustomerService{
	@Autowired
	private CustomerRepo custRepo;
	
	public void addCustomer(Customer cust) {
		custRepo.save(cust);
	}
	public List<Customer> getAllCustomer(){
	return	custRepo.findAll();
	}
	public Optional<Customer> getCustomerById(Integer id) {
		return custRepo.findById(id);
	}
	public String deleteById(Integer id) {
		 custRepo.deleteById(id);
		 return "record on "+id+" deleted succesfully. ";
	}

}
