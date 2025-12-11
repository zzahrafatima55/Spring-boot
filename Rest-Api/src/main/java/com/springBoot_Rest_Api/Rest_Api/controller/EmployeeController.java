package com.springBoot_Rest_Api.Rest_Api.controller;

import com.springBoot_Rest_Api.Rest_Api.DTO.EmployeeDto;
import com.springBoot_Rest_Api.Rest_Api.services.employeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/employee")
public class EmployeeController {
    private final employeeService employeeServ;
    public EmployeeController(employeeService employeeServ){
        this.employeeServ = employeeServ;
    }
    @GetMapping("/{id}")
    public EmployeeDto getEmployee(@PathVariable("id")Long empId){
        return employeeServ.getEmployeeId(empId);

    }
    @PostMapping  (path="/addEmployee")
public EmployeeDto getEmployeeById(@RequestBody EmployeeDto employeeDto){
    return employeeServ.addEmployee(employeeDto);
    }
    @GetMapping(path="/all")
    public List<EmployeeDto> getAllEmployee(){
        return employeeServ.getAllEmployee();
    }
}
