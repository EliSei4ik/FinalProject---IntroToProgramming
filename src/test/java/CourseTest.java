import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testConstructorAndTitleCase() {
        Department dept = new Department("computer science");
        Course course = new Course("introduction to programming", 3.0, dept);

        assertTrue(course.getCourseId().startsWith("C-" + dept.getDepartmentId() + "-"));
        assertEquals("Introduction To Programming", course.getCourseName());
        assertEquals(3.0, course.getCredits());
        assertEquals(dept, course.getDepartment());
        assertTrue(course.getAssignments().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
        assertTrue(course.getFinalScores().isEmpty());
    }

    @Test
    void testSetCourseNameTitleCase() {
        Department dept = new Department("math");
        Course course = new Course("calculus 1", 3.0, dept);

        course.setCourseName("linear algebra");
        assertEquals("Linear Algebra", course.getCourseName());
    }

    @Test
    void testIsAssignmentWeightValid() {
        Department dept = new Department("computer science");
        Course course = new Course("programming 1", 3.0, dept);

        assertFalse(course.isAssignmentWeightValid());

        assertTrue(course.addAssignment("Assignment 1", 40.0));
        assertFalse(course.isAssignmentWeightValid());

        assertTrue(course.addAssignment("Final Exam", 60.0));
        assertTrue(course.isAssignmentWeightValid());

        assertTrue(course.addAssignment("Bonus", 10.0));
        assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void testRegisterStudent() {
        Address addr = new Address(123, "Decarie Blvd", "Montreal", Address.Province.QC, "H3Z2Y7");
        Department dept = new Department("computer science");
        Student s1 = new Student("nabil idontknowhislastname", Student.Gender.MALE, addr, dept);
        Course course = new Course("programming 1", 3.0, dept);
        course.addAssignment("Assignment 1", 50.0);
        course.addAssignment("Exam 1", 50.0);

        assertTrue(course.registerStudent(s1));
        assertFalse(course.registerStudent(s1)); // duplicate
        assertFalse(course.registerStudent(null));

        assertEquals(1, course.getRegisteredStudents().size());
        assertTrue(s1.getRegisteredCourses().contains(course));
        assertEquals(1, course.getFinalScores().size());
        assertNull(course.getFinalScores().get(0));
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    void testCalcStudentsAverage() {
        Address addr = new Address(123, "Decarie Blvd", "Montreal", Address.Province.QC, "H3Z2Y7");
        Department dept = new Department("computer science");
        Student s1 = new Student("finnegan something", Student.Gender.MALE, addr, dept);
        Student s2 = new Student("sarah sunshine", Student.Gender.FEMALE, addr, dept);
        Course course = new Course("programming 1", 3.0, dept);

        course.addAssignment("Assignment 1", 40.0);
        course.addAssignment("Final Exam", 60.0);
        course.registerStudent(s1);
        course.registerStudent(s2);

        // s1: 80 * 0.4 + 90 * 0.6 = 86
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        // s2: 70 * 0.4 + 80 * 0.6 = 76
        course.getAssignments().get(0).getScores().set(1, 70);
        course.getAssignments().get(1).getScores().set(1, 80);

        int[] averages = course.calcStudentsAverage();
        assertEquals(2, averages.length);
        assertEquals(86, averages[0]);
        assertEquals(76, averages[1]);
    }

    @Test
    void testGenerateScores() {
        Address addr = new Address(123, "Decarie Blvd", "Montreal", Address.Province.QC, "H3Z2Y7");
        Department dept = new Department("computer science");
        Student s1 = new Student("finnegan something", Student.Gender.MALE, addr, dept);
        Student s2 = new Student("sarah sunshine", Student.Gender.MALE, addr, dept);
        Course course = new Course("programming 1", 3.0, dept);

        course.addAssignment("Assignment 1", 50.0);
        course.addAssignment("Final Exam", 50.0);
        course.registerStudent(s1);
        course.registerStudent(s2);

        course.generateScores();

        assertEquals(2, course.getFinalScores().size());
        for (Integer finalScore : course.getFinalScores()) {
            assertNotNull(finalScore);
            assertTrue(finalScore >= 0 && finalScore <= 100);
        }
    }

    @Test
    void testToSimplifiedStringAndToString() {
        Address addr = new Address(123, "Decarie Blvd", "Montreal", Address.Province.QC, "H3Z2Y7");
        Department dept = new Department("computer science");
        Student s1 = new Student("khoi nguyen", Student.Gender.MALE, addr, dept);
        Course course = new Course("programming 1", 3.0, dept);

        course.addAssignment("Final Exam", 100.0);
        course.registerStudent(s1);

        String simplified = course.toSimplifiedString();
        assertTrue(simplified.contains(course.getCourseId()));
        assertTrue(simplified.contains("Programming 1"));
        assertTrue(simplified.contains("3.0"));
        assertTrue(simplified.contains("Computer Science"));

        String full = course.toString();
        assertTrue(full.contains("isAssignmentWeightValid=true"));
        assertTrue(full.contains("Khoi Nguyen"));
    }
}