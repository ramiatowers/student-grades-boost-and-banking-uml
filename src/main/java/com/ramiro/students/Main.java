package com.ramiro.students;

import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 3 & 5) Map<String, Student> with 4 classmates
        Map<String, Student> students = new LinkedHashMap<>();
        students.put("Alice", new Student("Alice", 84));
        students.put("Bob", new Student("Bob", 91));
        students.put("Cara", new Student("Cara", 67));
        students.put("Diego", new Student("Diego", 100)); // already max

        System.out.println("Before:");
        students.values().forEach(System.out::println);

        // 4) Increase grades by 10%
        StudentUtils.increaseGrades(students);

        System.out.println("\nAfter (+10% capped at 100):");
        students.values().forEach(System.out::println);
    }
}
