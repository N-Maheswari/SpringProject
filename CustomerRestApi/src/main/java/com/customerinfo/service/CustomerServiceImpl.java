package com.customerinfo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.customerinfo.dto.CustomerDTO;
import com.customerinfo.entity.Customer;
import com.customerinfo.mapper.CustomerMapper;
import com.customerinfo.repository.CustomerRepository;


@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository customerRepository;
	
	@Override
	public CustomerDTO createCustomer(CustomerDTO cdto) {
		Customer customer =CustomerMapper.mapToEntity(cdto);
		return CustomerMapper.mapToDTO(customerRepository.save(customer));
	}

	@Override
	public CustomerDTO viewCustomerById(Long id) {
		Customer customer=customerRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Invalid ID"));
		return CustomerMapper.mapToDTO(customer);
	}

	@Override
	public List<CustomerDTO> viewAllCustomer() {
		return customerRepository.findAll()
				.stream()
				.map(CustomerMapper::mapToDTO)
				.collect(Collectors.toList());
		
	}

	@Override
	public CustomerDTO updateCustomer(Long id, CustomerDTO cdto) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Invalid ID"));
		customer.setName(cdto.getName());
		customer.setAge(cdto.getAge());
		customer.setAddress(cdto.getAddress());
		customer.setEmail(cdto.getEmail());
	
		return CustomerMapper.mapToDTO(customerRepository.save(customer));
	}

	@Override
	public void deleteCustomerById(Long id) {
		customerRepository.deleteById(id);
		
	}

}
