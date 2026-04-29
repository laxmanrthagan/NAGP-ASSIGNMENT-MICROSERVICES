package com.nagarro.nagp.ach.database.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nagarro.nagp.ach.repositories.ACHTransferRepository;

/**
 * @author laxmanthagan
 *
 */
@Configuration
public class LoadDatabase {
	private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

	@Bean
	CommandLineRunner initDatabase(ACHTransferRepository achTransferRepository) {
		return args -> {
			log.info("Preloading ");
		};
	}
}
