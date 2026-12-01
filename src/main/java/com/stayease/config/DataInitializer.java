package com.stayease.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.stayease.role.Role;
import com.stayease.role.RoleRepository;

@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner initializeRole(RoleRepository roleRepository) {
		
		return args -> {
			
			if(roleRepository.findByName("OWNER").isEmpty()) {
				roleRepository.save(new Role("OWNER"));
			}
			
			if(roleRepository.findByName("MANAGER").isEmpty()) {
				roleRepository.save(new Role("MANAGER"));
			}
			
			if(roleRepository.findByName("TENANT").isEmpty()) {
				roleRepository.save(new Role("TENANT"));
			}
			
			
		};
	}
	
}
