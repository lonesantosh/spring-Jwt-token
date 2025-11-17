package com.nt.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.nt.model.Users;
import com.nt.repo.UsersRepo;

@Component
public class AdminUserInitializer {

	@Bean
	public CommandLineRunner runner(UsersRepo repo,PasswordEncoder encode) {
		return args ->{
			
			if(repo.findByUsername("lone").isEmpty()) {
				Users user=new Users();
				user.setUsername("lone");
				user.setPassword(encode.encode("lone123"));
				user.setRole("Admin");
				repo.save(user);
				System.out.println("default user is created");
				}
		};
	}
}
