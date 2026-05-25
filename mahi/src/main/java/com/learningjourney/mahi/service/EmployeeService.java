package com.learningjourney.mahi.service;

import com.learningjourney.mahi.dto.EmployeeRequestDTO;
import com.learningjourney.mahi.dto.EmployeeResponseDTO;
import com.learningjourney.mahi.entity.Employee;
import com.learningjourney.mahi.exception.UserNotFoundException;
import com.learningjourney.mahi.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repository;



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
        employee.setPassword(request.getPassword());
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
}
