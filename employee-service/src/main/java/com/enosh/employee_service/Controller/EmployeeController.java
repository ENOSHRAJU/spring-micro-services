package com.enosh.employee_service.Controller;

import com.enosh.employee_service.Model.Employee;
import com.enosh.employee_service.Repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeController.class);
    @Autowired
    private EmployeeRepository repository;

    @PostMapping
    public Employee add(@RequestBody Employee employee) {
        LOGGER.info("employee added: {}", employee);
        return repository.add(employee);
    }

    @GetMapping
    public List<Employee> findAll() {
        LOGGER.info("Employee find all");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Employee findById(@PathVariable Long id) {
        LOGGER.info("Employee find by id: {}", id);
        return repository.findById(id);
    }

    @GetMapping("/department/{id}")
    public List<Employee> findByDepartment(@PathVariable Long id) {
        LOGGER.info("Employee in department: {}", id);
        return repository.findByDepartment(id);
    }
}
