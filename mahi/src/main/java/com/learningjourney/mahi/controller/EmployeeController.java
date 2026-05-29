package com.learningjourney.mahi.controller;

import com.learningjourney.mahi.dto.EmployeeRequestDTO;
import com.learningjourney.mahi.dto.EmployeeResponseDTO;
import com.learningjourney.mahi.dto.LoginRequestDTO;
import com.learningjourney.mahi.dto.LoginResponseDTO;
import com.learningjourney.mahi.entity.Employee;
import com.learningjourney.mahi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;
    @PostMapping("createEmployee")
    public Map<String,Object> createEmployee(@RequestBody  Employee employee){
        Map<String,Object> response=new HashMap<>();
        if(employee.getUserName()==null || employee.getUserName().isEmpty()){
            throw new RuntimeException("Exception Caused,employee name is invalid",new Throwable());
        }
        Employee e=employeeService.createEmployee(employee);
        response.put("action","createEmployee");
        if(e!=null){
            response.put("message","yes");
            response.put("CreatedEmployee",e);
        }else{
            response.put("message","No,failed to create employee");

        }
        return response;
    }


    @GetMapping("getEmployee/{id}")
    public Map<String,Object> getEmployee(@PathVariable Long id){
        Map<String,Object> response=new HashMap<>();
        EmployeeResponseDTO
        employee=employeeService.getEmployee(id);


            response.put("action", "getEmployee");
            response.put("message", "yes");
            response.put("Employee", employee);

        return response;
    }
    @PostMapping("/registerEmployee")

    public Map<String,Object> registerEmployee(@Valid @RequestBody EmployeeRequestDTO request){
        System.out.println("registerEmployee :-->" +"username: "+request.getUsername()+ "password: "+request.getPassword());
        Map<String,Object> response =new HashMap<>();
            response.put("action","RegisterEmployee");
           EmployeeResponseDTO employee=employeeService.registerEmployee(request);
           if(employee!=null){
               response.put("message","Success");
               response.put("Employee Details",employee);
           }else{
               response.put("message","Failure,Error while Registering");

           }
           return response;
    }

    @GetMapping("/getAllEmployees")
    public Map<String,Object> getAllEmployees(){
        Map<String,Object> response=new HashMap<>();
        response.put("action","getAllEmployees");
        List<EmployeeResponseDTO> listEmployee=employeeService.getAllEmployeeDetails();
         response.put("status", !listEmployee.isEmpty() ?"yes":"no");
         response.put("message", !listEmployee.isEmpty() ?"All Employee details fetched successfully":"failed to fetch employee details");
        response.put("Employee details",listEmployee);
         return response;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO request){
        return employeeService.login(request);


    }
}
