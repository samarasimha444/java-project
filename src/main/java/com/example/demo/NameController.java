package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/names")
public class NameController {

    private final NameRepository repository;

    public NameController(NameRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Name addName(@RequestBody Name name) {
        return repository.save(name);
    }

    @GetMapping
    public List<Name> getNames() {
        return repository.findAll();
    }
}
