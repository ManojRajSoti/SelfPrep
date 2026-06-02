package com.learningjourney.mahi.service;

import com.learningjourney.mahi.entity.Employee;
import com.learningjourney.mahi.repository.EmployeeRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepository repository;

    public CustomUserDetailsService(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      Employee employee=  repository.findUserByUserName(username)
              .orElseThrow(()->new UsernameNotFoundException("User Not Found for username: "+username));
        return User.builder().username(employee.getUserName())
                .password(employee.getPassword())
                .authorities("ROLE_"+employee.getRole())
                .build();
    }
}
