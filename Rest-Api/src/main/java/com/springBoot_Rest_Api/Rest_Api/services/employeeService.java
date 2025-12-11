package com.springBoot_Rest_Api.Rest_Api.services;

import com.springBoot_Rest_Api.Rest_Api.DTO.EmployeeDto;
import com.springBoot_Rest_Api.Rest_Api.Entities.employeeEntity;
import com.springBoot_Rest_Api.Rest_Api.repositories.employeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
@Service

public class employeeService {
final employeeRepository employeeRepo;
private final ModelMapper modelMapper;
 public employeeService(employeeRepository employeeeRepo,ModelMapper modelMapper){
     this.employeeRepo = employeeeRepo;
     this.modelMapper=modelMapper;
 }
 public EmployeeDto getEmployeeId(Long id){
     employeeEntity employeEntity=employeeRepo.getById(id);
     return modelMapper.map(employeEntity,EmployeeDto.class);
 }
 public EmployeeDto addEmployee(EmployeeDto employeeDto){
     employeeEntity employeeEntity = modelMapper.map(employeeDto,employeeEntity.class);
     return modelMapper.map(employeeRepo.save(employeeEntity),EmployeeDto.class);
 }
 public List<EmployeeDto> getAllEmployee(){
     return employeeRepo.findAll().stream().map(employeeEntity->modelMapper.map(employeeEntity,EmployeeDto.class)).collect(Collectors.toList());
     //map(employeeEntity -> modelMapper(employeeEntity,EmployeeDto.class)).collect(Collector.toList());
 }
}
