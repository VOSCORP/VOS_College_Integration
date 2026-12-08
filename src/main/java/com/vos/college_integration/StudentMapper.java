package com.vos.college_integration;

public final class StudentMapper {

    public record V1(long id, String studentName, String group) {
    }

    public record V2(long id, String firstName, String lastName, String group) {
    }

    public static V1 v1(Student s) {
        return new V1(s.id(), s.firstName() + " " + s.lastName(), s.group());
    }

    public static V2 v2(Student s) {
        return new V2(s.id(), s.firstName(), s.lastName(), s.group());
    }
}
