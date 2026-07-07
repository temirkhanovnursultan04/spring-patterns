package kz.nurs.springpatterns.dao;

import kz.nurs.springpatterns.entity.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EmployeeDaoHibernateMockImpl implements EmployeeDao{

    // Внутреннее хранилище в памяти
    private final List<Employee> employees = new ArrayList<>();
    // Генератор ID для имитации БД
//    private final AtomicLong idGenerator = new AtomicLong(1);

    private final Random random;

    public EmployeeDaoHibernateMockImpl(Random random) {
        this.random = random;
    }

    @Override
    public Employee getById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Employee save(Employee employee) {
        // Если ID нет, значит это новый объект - "сохраняем"
        if (employee.getId() == null) {
            employee.setId(Math.abs(random.nextLong()));
            employees.add(employee);
        } else {
            // Если ID есть, имитируем обновление
            employees.removeIf(e -> e.getId().equals(employee.getId()));
            employees.add(employee);
        }
        return employee;
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees); // Возвращаем копию, чтобы защитить список
    }
}
