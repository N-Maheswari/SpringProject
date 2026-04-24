package com.customerinfo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customerinfo.dto.CustomerDTO;
import com.customerinfo.service.CustomerService;


@RestController
@RequestMapping("/customerapi")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/saveCustomer")
	public CustomerDTO insertCustomer(@RequestBody CustomerDTO cdto ) {
		return customerService.createCustomer(cdto);
	}
	
	@GetMapping("/customer/{id}")
	public CustomerDTO fetchCustomerById(@PathVariable Long id) {
		return customerService.viewCustomerById(id);
	}
	@GetMapping("/customer")
	public List<CustomerDTO> fetchAll(){
		
		return customerService.viewAllCustomer();
	}
	@PutMapping("/updateCustomer{id}")
	public CustomerDTO updateCustomerById(@PathVariable Long id, @RequestBody CustomerDTO cdto) {
		return customerService.updateCustomer(id, cdto);
	}
	@DeleteMapping("/deleteCustomer/{id}")
	public String deleteCustomerById(@PathVariable long id) {
		
		customerService.deleteCustomerById(id);
		return "Product Deleted Successfully";
	}
	

}
