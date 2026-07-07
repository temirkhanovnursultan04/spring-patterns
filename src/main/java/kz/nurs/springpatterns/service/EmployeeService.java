package kz.nurs.springpatterns.service;

import kz.nurs.springpatterns.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee getById(Long id);
    Employee save(Employee employee);
    List<Employee> findAll();
}
