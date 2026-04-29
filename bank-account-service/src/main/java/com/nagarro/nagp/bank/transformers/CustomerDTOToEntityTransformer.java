package com.nagarro.nagp.bank.transformers;

import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.nagarro.nagp.bank.dto.response.CustomerDTO;
import com.nagarro.nagp.bank.entity.Customer;

/**
 * @author laxmanthagan
 *
 */
@Component
public class CustomerDTOToEntityTransformer implements Function<CustomerDTO, Customer> {

	@Override
	public Customer apply(CustomerDTO customerDTO) {
		Customer customer = new Customer();
		customer.setCustomerId(customerDTO.getCustomerId());
		customer.setCustomerName(customerDTO.getCustomerName());
		customer.setCustomerAddress(customerDTO.getCustomerAddress());
		customer.setCustomerEmail(customerDTO.getCustomerEmail());
		customer.setCustomerType(customerDTO.getCustomerType());
		customer.setPassword(customerDTO.getPassword());
		customer.setUserName(customerDTO.getUserName());
		return customer;
	}

}
