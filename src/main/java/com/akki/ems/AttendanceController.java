package com.akki.ems;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    private final AttendanceRepository repository;
    private final EmployeeService employees;

    public AttendanceController(AttendanceRepository repository, EmployeeService employees) {
        this.repository = repository;
        this.employees = employees;
    }

    @GetMapping
    public List<Attendance> list() { return repository.findAll(); }

    @GetMapping("/report")
    public List<AttendanceReport> report() { return repository.report(); }

    @PostMapping
    public Attendance mark(@RequestBody Attendance attendance) {
        if (attendance.getEmployee() == null || attendance.getDate() == null || attendance.getStatus() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Employee, date and status are required");
        }
        Employee employee = employees.get(attendance.getEmployee().getId());
        if (repository.existsByEmployeeIdAndDate(employee.getId(), attendance.getDate())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Attendance already marked");
        }
        attendance.setEmployee(employee);
        return repository.save(attendance);
    }
}
