package com.vos.college_integration;

public interface StudentDirectory {

    java.util.Optional<Student> findById(long id);
}
