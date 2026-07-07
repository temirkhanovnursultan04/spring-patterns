package kz.nurs.springpatterns.dao;

import kz.nurs.springpatterns.entity.Employee;

import java.util.List;

public interface EmployeeDao {
    Employee getById(Long id);
    Employee save(Employee employee);
    List<Employee> findAll();
}
