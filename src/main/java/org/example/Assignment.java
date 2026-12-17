package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * This class contains everything regarding formatting and there being a valid assignment,
 * as well as its relation to a student and its weight in a course.
 * @author Elisei Lutcenko
 * @version 1.1
 */

@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    /**
     * definition, format and propreties of assignments
     * @param assignmentName the name of the assignment
     * @param weight how much its grade is worth compared to other graded work
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average
     * @return returns an assignment average grade of 0 if there are 0 assignments, or returns the average grade for the assignments
     */
    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        return (count == 0) ? 0.0 : sum / count;
    }


    /**
     * generates a random score for all students in an assignment
     */
    public void generateRandomScore() {
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int bucket = random.nextInt(11); // generates a random number in [0, 10]
            int generatedScore;

            if (bucket == 0) {
                generatedScore = random.nextInt(60);          // if the number is 0, then generate a random score in range [0, 60)
            } else if (bucket <= 2) {
                generatedScore = 60 + random.nextInt(10);     // if the number is 1, 2, then generate a random score in range [60, 70)
            } else if (bucket <= 4) {
                generatedScore = 70 + random.nextInt(10);     // if the number is 3, 4, then generate a random score in range [70, 80)
            } else if (bucket <= 8) {
                generatedScore = 80 + random.nextInt(10);     // if the number is 5, 6, 7, 8, then generate a random score in range [80, 90)
            } else {
                generatedScore = 90 + random.nextInt(11);     // if the number is 9, 10, then generate a random score in range [90, 100]
            }

            scores.set(i, generatedScore);
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}
