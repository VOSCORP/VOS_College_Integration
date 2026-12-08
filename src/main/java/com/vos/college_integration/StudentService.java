package com.vos.college_integration;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentDirectory directory;

    public StudentService(StudentDirectory directory) {
        this.directory = directory;
    }

    public Student get(long id) {
        if (id <= 0) {
            throw new ApiFailure(400, "VALIDATION_FAILED", "ID must be positive");
        }
        return directory.findById(id)
                .orElseThrow(() -> new ApiFailure(404, "STUDENT_NOT_FOUND", "Student not found"));
    }
}
