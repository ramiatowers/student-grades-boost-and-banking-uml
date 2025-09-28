package com.ramiro.students;

import java.util.Map;

public final class StudentUtils {
    private StudentUtils() {}

    // Increases all grades by 10% (rounded) and caps at 100.
    public static Map<String, Student> increaseGrades(Map<String, Student> map) {
        for (Student s : map.values()) {
            int boosted = (int) Math.round(s.getGrade() * 1.10);
            if (boosted > 100) boosted = 100;
            s.setGrade(boosted);
        }
        return map; // same map, now updated
    }
}