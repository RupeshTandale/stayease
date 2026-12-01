package com.stayease.user;

import java.util.stream.Collectors;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.stayease.role.Role;
import com.stayease.user.model.User;
import com.stayease.user.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private final UserRepository userRepository;

	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found."));
		
		// here user.getRoles() from user will return role object e.g Role(id = 1, name = "OWNER"
		// so we only get the names and add it to list of string if multiple roles are present		
		
		String[] roles = user.getRoles().stream().map(Role::getName).collect(Collectors.toList())
				.toArray(new String[0]);

		// Spring demands you return a UserDetails. Your own User doesn’t implement that
		// interface, so Spring can’t use it. Spring’s User already does, so you copy
		// your data into one:
		
		// Or else you would have to implement UserDetails in and its method in CustomUserDetails class and user it.

		return org.springframework.security.core.userdetails.User
				.withUsername(user.getEmail())
				.password(user.getPassword())
				.roles(roles)
				.disabled(!user.isActive())
				.build();
	}

}
