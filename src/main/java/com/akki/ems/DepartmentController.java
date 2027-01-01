package com.akki.ems;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Department> list() { return repository.findAll(); }

    @PostMapping
    public Department add(@Valid @RequestBody Department department) {
        return repository.save(department);
    }
}
