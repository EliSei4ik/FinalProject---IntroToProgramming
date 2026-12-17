package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * This class contains everything regarding formatting and there being a valid student,
 * as well as his/her relation to a course and department, and his/her grades.
 * @author Elisei Lutcenko
 * @version 1.2
 */

@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * formats the student's name to title case
     * @param studentName name of the student
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     *  registers a course, this method
     *  (1) adds the course to the student's registeredCourses list,
     *  (2) adds the student to the course's registeredStudents list,
     *  (3) appends a null for the scores of each assignment of the course.
     * @param course the course that is being registered
     * @return returns true if course gets registered. If the course is already registered (exists in the student's registeredCourses list), directly returns false without adding anything.
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        if (!course.getRegisteredStudents().contains(this)) {
            course.getRegisteredStudents().add(this);
        }

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }
        course.getFinalScores().add(null);

        return true;
    }

    /**
     * drops a course, an undo to registering a course
     * @param course the course being dropped
     * @return returns true if course gets dropped, false if course doesnt exist or invalid
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        int idx = course.getRegisteredStudents().indexOf(this);
        if (idx != -1) {
            course.getRegisteredStudents().remove(idx);
            if (idx < course.getFinalScores().size()) {
                course.getFinalScores().remove(idx);
            }
            for (Assignment assignment : course.getAssignments()) {
                if (idx < assignment.getScores().size()) {
                    assignment.getScores().remove(idx);
                }
            }
        }
        return true;
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("%s - %s (%s)", studentId, studentName, deptName);
    }

    @Override
    public String toString() {
        StringBuilder coursesStr = new StringBuilder("[");
        for (int i = 0; i < registeredCourses.size(); i++) {
            Course c = registeredCourses.get(i);
            String courseDept = (c.getDepartment() != null) ? c.getDepartment().getDepartmentName() : "N/A";
            coursesStr.append(String.format("%s: %s (%s)", c.getCourseId(), c.getCourseName(), courseDept));
            if (i < registeredCourses.size() - 1) {
                coursesStr.append(", ");
            }
        }
        coursesStr.append("]");

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=" + coursesStr +
                '}';
    }
}