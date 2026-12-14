package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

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

    public void generateRandomScore() {
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int bucket = random.nextInt(11); // [0, 10]
            int generatedScore;

            if (bucket == 0) {
                generatedScore = random.nextInt(60);          // [0, 60)
            } else if (bucket <= 2) {
                generatedScore = 60 + random.nextInt(10);     // [60, 70)
            } else if (bucket <= 4) {
                generatedScore = 70 + random.nextInt(10);     // [70, 80)
            } else if (bucket <= 8) {
                generatedScore = 80 + random.nextInt(10);     // [80, 90)
            } else {
                generatedScore = 90 + random.nextInt(11);     // [90, 100]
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
