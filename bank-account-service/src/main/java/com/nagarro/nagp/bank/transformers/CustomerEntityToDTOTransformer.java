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
public class CustomerEntityToDTOTransformer implements Function<Customer, CustomerDTO> {

	@Override
	public CustomerDTO apply(Customer customer) {
		CustomerDTO customerDTO = new CustomerDTO();
		customerDTO.setCustomerAddress(customer.getCustomerAddress());
		customerDTO.setCustomerEmail(customer.getCustomerEmail());
		customerDTO.setCustomerId(customer.getCustomerId());
		customerDTO.setCustomerName(customer.getCustomerName());
		customerDTO.setCustomerType(customer.getCustomerType());
		customerDTO.setPassword(customer.getPassword());
		customerDTO.setUserName(customer.getUserName());
		return customerDTO;
	}

}
