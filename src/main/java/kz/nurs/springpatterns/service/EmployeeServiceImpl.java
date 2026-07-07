package kz.nurs.springpatterns.service;

import kz.nurs.springpatterns.client.HRClient;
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
    private HRClient hrClient;

    public EmployeeServiceImpl(EmployeeDao employeeDao, HRClient hrClient) {
        this.employeeDao = employeeDao;
        this.hrClient = hrClient;
    }

    @Override
    public Employee getById(Long id) {
        return employeeDao.getById(id);
    }

    @Override
    public Employee save(Employee employee) {
        System.out.println(hrClient.isEmployeeExist(employee.getId()));
        return employeeDao.save(employee);
    }

    @Override
    public List<Employee> findAll() {
        return employeeDao.findAll();
    }
}
