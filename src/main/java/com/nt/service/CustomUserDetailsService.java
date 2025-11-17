package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.nt.repo.UsersRepo;

@Component
public class CustomUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UsersRepo repo;
	
@Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
	return repo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("user not found"));
}
	
}
