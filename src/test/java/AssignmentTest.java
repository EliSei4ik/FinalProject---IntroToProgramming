import org.example.Assignment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssignmentTest {

    @Test
    void testConstructor() {
        Assignment a1 = new Assignment("Assignment 1", 10.0);
        Assignment a2 = new Assignment("Midterm", 20.0);

        assertNotNull(a1.getAssignmentId());
        assertTrue(a1.getAssignmentId().startsWith("A"));
        assertNotEquals(a1.getAssignmentId(), a2.getAssignmentId());
        assertEquals("Assignment 1", a1.getAssignmentName());
        assertEquals(10.0, a1.getWeight());
        assertTrue(a1.getScores().isEmpty());
    }

    @Test
    void testCalcAssignmentAvg() {
        Assignment a = new Assignment("Quiz 1", 5.0);

        // empty list - 0
        assertEquals(0.0, a.calcAssignmentAvg());

        // nulls - 0
        a.getScores().add(null);
        assertEquals(0.0, a.calcAssignmentAvg());

        // mix of grades and null ignores nulls
        a.getScores().add(80);
        a.getScores().add(90);
        a.getScores().add(100);
        assertEquals(90.0, a.calcAssignmentAvg(), 0.0001);
    }

    @Test
    void testGenerateRandomScore() {
        Assignment assignment2 = new Assignment("Exam 1", 20.0);
        for (int i = 0; i < 10; i++) {
            assignment2.getScores().add(null);
        }

        assignment2.generateRandomScore();
        assertEquals(10, assignment2.getScores().size());
        for (Integer score : assignment2.getScores()) {
            assertNotNull(score);
            assertTrue(score >= 0 && score <= 100);
        }
    }

    @Test
    void testToString() {
        Assignment a = new Assignment("Lab 1", 15.0);
        String str = a.toString();
        assertTrue(str.contains(a.getAssignmentId()));
        assertTrue(str.contains("Lab 1"));
        assertTrue(str.contains("15.0"));
    }
}