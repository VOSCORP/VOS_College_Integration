package com.vos.college_integration;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.Map;
import io.swagger.v3.oas.annotations.Hidden;

@Hidden
@RestController
@RequestMapping("/mock-gov")
public class MockGovController {

    private volatile boolean available = true;

    @PostMapping("/availability/{value}")
    public Map<String, Boolean> toggle(@PathVariable boolean value) {
        available = value;
        return Map.of("available", value);
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<?> get(@PathVariable long id) {
        if (!available) {
            return ResponseEntity.status(503).build();
        }
        if (id != 1) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Map.of("fullName", "Асан Алиев", "group", "РПО-1-24К", "newField", "ignored"));
    }
}
