package org.example.dto;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.experimental.FieldDefaults;

@FieldDefaults (level = AccessLevel.PRIVATE)
@Builder
public class Student {
    private String studentName;

    private String studentEmail;

    private int age;

    private String departent;

    public Student(String studentName, String studentEmail, int age, String departent) {
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.age = age;
        this.departent = departent;
    }
}
