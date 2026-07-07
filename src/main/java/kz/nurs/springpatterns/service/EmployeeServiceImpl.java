package kz.nurs.springpatterns.service;

import kz.nurs.springpatterns.dao.EmployeeDao;
import kz.nurs.springpatterns.dao.EmployeeDaoHibernateMockImpl;
import kz.nurs.springpatterns.dao.EmployeeDaoJDBCMockImpl;
import kz.nurs.springpatterns.entity.Employee;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeDao employeeDao;

    public EmployeeServiceImpl(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public Employee getById(Long id) {
        return employeeDao.getById(id);
    }

    @Override
    public Employee save(Employee employee) {
        return employeeDao.save(employee);
    }

    @Override
    public List<Employee> findAll() {
        return employeeDao.findAll();
    }
}
