package com.akki.ems;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/roles")
public class RoleController {
    private final RoleRepository repository;

    public RoleController(RoleRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Role> list() { return repository.findAll(); }

    @PostMapping
    public Role add(@Valid @RequestBody Role role) { return repository.save(role); }
}
