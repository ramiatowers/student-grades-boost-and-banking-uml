package com.ramiro.students;

import java.util.Objects;

public class Student {
    private final String name;
    private int grade; // 0..100

    public Student(String name, int grade) {
        this.name = Objects.requireNonNull(name, "name");
        setGrade(grade);
    }

    public String getName() { return name; }
    public int getGrade() { return grade; }

    public void setGrade(int grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("grade must be in [0,100]");
        }
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + " → " + grade;
    }
}
