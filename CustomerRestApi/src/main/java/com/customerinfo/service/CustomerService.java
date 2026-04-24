package com.customerinfo.service;

import java.util.List;

import com.customerinfo.dto.CustomerDTO;

public interface CustomerService {

	CustomerDTO createCustomer(CustomerDTO cdto);
	CustomerDTO viewCustomerById(Long id);
	List<CustomerDTO> viewAllCustomer();
	CustomerDTO updateCustomer(Long id,CustomerDTO cdto);
	void deleteCustomerById(Long id);
	
}
