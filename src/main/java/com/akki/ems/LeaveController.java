package com.akki.ems;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/leaves")
public class LeaveController {
    private final LeaveRequestRepository repository;
    private final EmployeeService employees;

    public LeaveController(LeaveRequestRepository repository, EmployeeService employees) {
        this.repository = repository;
        this.employees = employees;
    }

    @GetMapping
    public List<LeaveRequest> list() { return repository.findAll(); }

    @PostMapping
    public LeaveRequest apply(@RequestBody LeaveRequest leave) {
        if (leave.getEmployee() == null || leave.getFromDate() == null || leave.getToDate() == null
                || leave.getToDate().isBefore(leave.getFromDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid leave request");
        }
        leave.setEmployee(employees.get(leave.getEmployee().getId()));
        leave.setStatus(LeaveRequest.Status.PENDING);
        return repository.save(leave);
    }

    @PutMapping("/{id}/status")
    public LeaveRequest decide(@PathVariable Long id, @RequestParam LeaveRequest.Status value) {
        LeaveRequest leave = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Leave not found"));
        if (leave.getStatus() != LeaveRequest.Status.PENDING || value == LeaveRequest.Status.PENDING) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Only a pending leave can be approved or rejected");
        }
        leave.setStatus(value);
        return repository.save(leave);
    }
}
