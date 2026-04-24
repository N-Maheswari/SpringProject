package com.customerinfo.mapper;

import com.customerinfo.dto.CustomerDTO;
import com.customerinfo.entity.Customer;


public class CustomerMapper {

	public static CustomerDTO mapToDTO(Customer customer) {
		
		CustomerDTO cdto =new CustomerDTO();
		cdto.setId(customer.getId());
		cdto.setName(customer.getName());
		cdto.setAge(customer.getAge());
		cdto.setAddress(customer.getAddress());
		cdto.setEmail(customer.getEmail());
		return cdto;
		
	}
	
	public static Customer mapToEntity(CustomerDTO cdto) {
		Customer customer = new Customer();
		customer.setId(cdto.getId());
		customer.setName(cdto.getName());
		customer.setAge(cdto.getAge());
		customer.setAddress(cdto.getAddress());
		customer.setEmail(cdto.getEmail());
		
		return customer;
	}

}
