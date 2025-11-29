package net.javaguides.ems.controller;

import net.javaguides.ems.dto.EmployeeDto;
import net.javaguides.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin()
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    //Build Add rest employee
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto savedEmployee= employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    //Build find employee by id
    @GetMapping("{Id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long Id){
        EmployeeDto employeeDto= employeeService.getEmployeeById(Id);
        return new ResponseEntity<>(employeeDto,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
        List<EmployeeDto> employeeDto= employeeService.getAllEmployees();
        return new ResponseEntity<>(employeeDto,HttpStatus.OK);
    }

    @PutMapping("{Id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("Id") Long employeeId, @RequestBody EmployeeDto updatedEmployeeDto){
        EmployeeDto savedEmployee= employeeService.updateEmployee(employeeId,updatedEmployeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.OK);
    }

    @DeleteMapping("{Id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("Id") Long employeeId) {

        employeeService.deleteEmployee(employeeId);
        ResponseEntity<String> employeeDeleted = new ResponseEntity<>("Employee deleted", HttpStatus.OK);
        return employeeDeleted;
    }
}
