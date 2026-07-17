
package com.performance.lab.springapp.employee;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Employee findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Employee not found: " + id
                        )
                );
    }

    public Employee create(Employee employee) {
        employee.setId(null);
        return repository.save(employee);
    }

    public Employee update(Long id, Employee updated) {
        Employee employee = findById(id);

        employee.setName(updated.getName());
        employee.setDepartment(updated.getDepartment());
        employee.setSalary(updated.getSalary());
        employee.setEmail(updated.getEmail());

        return repository.save(employee);
    }

    public void delete(Long id) {
        Employee employee = findById(id);
        repository.delete(employee);
    }
}