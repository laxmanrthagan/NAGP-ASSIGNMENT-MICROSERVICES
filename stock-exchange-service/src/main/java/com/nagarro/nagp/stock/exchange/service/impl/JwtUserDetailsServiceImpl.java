package com.nagarro.nagp.stock.exchange.service.impl;

import java.util.ArrayList;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * @author laxmanthagan
 *
 */
@Service
public class JwtUserDetailsServiceImpl implements UserDetailsService {

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		if ("Laxman".equalsIgnoreCase(username)) {
			return new User("Laxman", "$2a$10$9ys.b9eWNaFqG6RIgsa37O5EfbL1pQO4pL8X4DzmHmHEFKZHd/F/u",
					new ArrayList<>());
		} else {
			throw new UsernameNotFoundException("User not found with username: " + username);
		}
	}


}
