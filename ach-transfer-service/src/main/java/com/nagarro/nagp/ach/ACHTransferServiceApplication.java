package com.nagarro.nagp.ach;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

/**
 * @author laxmanthagan
 *
 */
@SpringBootApplication
@EnableEurekaClient
public class ACHTransferServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ACHTransferServiceApplication.class, args);
	}

	/**
	 * @return
	 */
	@Bean
	RestTemplate restTemplate() {
		return new RestTemplate();
	}

}
