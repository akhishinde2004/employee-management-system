package com.akki.ems;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> list() { return repository.findAll(); }

    public Employee get(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    public Employee add(Employee employee) {
        if (repository.existsByEmail(employee.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        return repository.save(employee);
    }

    public Employee update(Long id, Employee data) {
        Employee employee = get(id);
        employee.setName(data.getName());
        employee.setEmail(data.getEmail());
        employee.setDepartment(data.getDepartment());
        employee.setRole(data.getRole());
        return repository.save(employee);
    }

    public void delete(Long id) { repository.delete(get(id)); }
}
