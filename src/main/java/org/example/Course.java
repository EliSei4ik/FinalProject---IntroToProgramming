package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Connects departments, assignments, and students (`C-D01-01`),
 * validates 100% total weights, and displays formatted score tables.
 * @author Elisei Lutcenko
 * @version 1.3
 */

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;

    /**
     * definition, format and properties of a course
     * @param courseName the name of the course
     * @param credits the amount of credits that the course is worth
     * @param department The name of the department that the course is related to
     */
    public Course(String courseName, double credits, Department department) {
        String deptId = (department != null && department.getDepartmentId() != null)
                ? department.getDepartmentId()
                : "D00";
        this.courseId = String.format("C-%s-%02d", deptId, nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Formats the name of the course to title case
     * @param courseName the formatted name of the course
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * checks if the sum of weights of all assignments of that course equals to 100%.
     * @return returns true when the assignment weights are valid, returns false otherwise
     */
    public boolean isAssignmentWeightValid() {
        double totalWeight = 0.0;
        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }
        return Math.abs(totalWeight - 100.0) < 0.0001;
    }

    /**
     * adds a student to the student list of the course
     * @param student The name of the student
     * @return returns true and adds the student to the course list if student is valid
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);

        return true;
    }

    /**
     * calculates the weighted average score of all students
     * @return returns the average grades of all students in the course
     */
    public int[] calcStudentsAverage() {
        int studentCount = registeredStudents.size();
        int[] averages = new int[studentCount];

        for (int i = 0; i < studentCount; i++) {
            double weightedSum = 0.0;
            for (Assignment assignment : assignments) {
                if (i < assignment.getScores().size() && assignment.getScores().get(i) != null) {
                    weightedSum += assignment.getScores().get(i) * (assignment.getWeight() / 100.0);
                }
            }
            averages[i] = (int) Math.round(weightedSum);
        }

        return averages;
    }

    /**
     * adds a new assignment to the course
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assigment (how much it counts for)
     * @return always returns true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        finalScores.clear();
        for (int avg : averages) {
            finalScores.add(avg);
        }
    }


    public void displayScores() {
        System.out.printf("Course: %s(%s)%n", courseName, courseId);

        System.out.printf("%-24s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        int[] averages = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%24s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                Integer score = (i < assignment.getScores().size()) ? assignment.getScores().get(i) : null;
                System.out.printf("%15s", (score != null) ? score : "N/A");
            }
            System.out.printf("%15d%n", averages[i]);
        }

        System.out.printf("%24s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * converts a course to a simple string
     * @return  returns a simple string: the courseId, courseName, credits, and departmentName.
     */
    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("%s - %s (%.1f credits, %s)", courseId, courseName, credits, deptName);
    }

    @Override
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";

        StringBuilder studentsStr = new StringBuilder("[");
        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsStr.append(registeredStudents.get(i).toSimplifiedString());
            if (i < registeredStudents.size() - 1) {
                studentsStr.append(", ");
            }
        }
        studentsStr.append("]");

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + deptName + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=" + studentsStr +
                ", isAssignmentWeightValid=" + isAssignmentWeightValid() +
                '}';
    }
}