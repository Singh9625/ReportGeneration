package in.ashokit.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.Models.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer> {
	//public void addCustomer(Customer cust);
	//public String getCustomerById(id);
}
