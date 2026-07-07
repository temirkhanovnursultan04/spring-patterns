package kz.nurs.springpatterns.service;

import kz.nurs.springpatterns.dao.EmployeeDao;
import kz.nurs.springpatterns.entity.Employee;

import java.util.List;

public class EmployeeServiceImplManualSingleton implements EmployeeService {

    // 1. Статическая переменная для хранения единственного экземпляра
    private static EmployeeServiceImplManualSingleton instance;
    private final EmployeeDao employeeDao;

    // 2. Приватный конструктор (запрещает создание через new извне)
    private EmployeeServiceImplManualSingleton(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    // 3. Статический метод доступа (с ленивой инициализацией)
    public static synchronized EmployeeServiceImplManualSingleton getInstance(EmployeeDao employeeDao) {
        if (instance == null) {
            instance = new EmployeeServiceImplManualSingleton(employeeDao);
        }
        return instance;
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
