package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private List<Integer> finalScores;
    private static int nextId = 1;

    public Course(String courseName, double credits) {
        this.courseId = String.format("C-D00-%02d", nextId++);
        this.courseName = courseName;
        this.credits = credits;
        this.finalScores = new ArrayList<>();
    }

    public String toSimplifiedString() {
        return String.format("%s - %s (%.1f credits)", courseId, courseName, credits);
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                '}';
    }
}