package com.enosh.department_service.Client;

import com.enosh.department_service.Model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange
public interface EmployeeClient {

    @GetMapping("/employee/department/{id}")
    public List<Employee> findByDepartment(@PathVariable Long id);

}
