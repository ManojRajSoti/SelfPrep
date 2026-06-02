package com.learningjourney.mahi.service;

import com.learningjourney.mahi.config.SecurityConfig;
import com.learningjourney.mahi.dto.EmployeeRequestDTO;
import com.learningjourney.mahi.dto.EmployeeResponseDTO;
import com.learningjourney.mahi.dto.LoginRequestDTO;
import com.learningjourney.mahi.dto.LoginResponseDTO;
import com.learningjourney.mahi.entity.Employee;
import com.learningjourney.mahi.exception.UserNotFoundException;
import com.learningjourney.mahi.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EmployeeService {
    private EmployeeRepository repository;
    SecurityConfig securityConfig;
    JWTService jwtService;

    public EmployeeService(EmployeeRepository repository, SecurityConfig securityConfig, JWTService jwtService) {
        this.repository = repository;
        this.securityConfig = securityConfig;
        this.jwtService = jwtService;
    }

    public Employee createEmployee(Employee employee){

        return repository.save(employee);


    }

    public EmployeeResponseDTO getEmployee(Long id) {
       Employee  employee= repository.findById(id).orElseThrow(()->
               new UserNotFoundException(
                       "User Not found for given id: " + id
               ));

       return  mapToDTO(employee);
    }

    public EmployeeResponseDTO registerEmployee(EmployeeRequestDTO request) {
        Employee employee=new Employee();
        employee.setUserName(request.getUsername());
        employee.setEmail(request.getEmail());
        employee.setAddress(request.getAddress());
        employee.setPassword(securityConfig.passwordEncoder().encode(request.getPassword()));
        employee.setRole(request.getRole());
        Employee savedEmployee= repository.save(employee);
       return new EmployeeResponseDTO(savedEmployee.getId(), savedEmployee.getUserName(), savedEmployee.getEmail(),savedEmployee.getAddress());
    }

    public List<EmployeeResponseDTO> getAllEmployeeDetails() {
        List<EmployeeResponseDTO>dtoList=new LinkedList<>();
        List<Employee> allEmployees=repository.findAll();
        for(Employee allEmployee: allEmployees){
            dtoList.add(mapToDTO(allEmployee));
        }
        return dtoList;
    }

    private EmployeeResponseDTO mapToDTO(
            Employee employee) {

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getUserName(),
                employee.getEmail(),
                employee.getAddress()
        );
    }

    public LoginResponseDTO login(@Valid LoginRequestDTO request) {

       Employee result= repository.findUserByUserName(request.getUsername())
               .orElseThrow(()->new UserNotFoundException("Invalid User"));

       EmployeeResponseDTO responseDTO=new EmployeeResponseDTO(result.getId(),result.getUserName(),result.getEmail(),result.getAddress());

        boolean isPasswordCorrect=securityConfig.passwordEncoder().matches(request.getPassword(), result.getPassword());

        if(!isPasswordCorrect){
            throw new RuntimeException("Invalid Password");
        }
        Map<String,Object> claims=new HashMap<>();
        claims.put("role",result.getRole());
        String token= jwtService.generateToken(claims,request.getUsername());
        return new LoginResponseDTO(true,token,"Logged In Successfully","Bearer");
    }
}
