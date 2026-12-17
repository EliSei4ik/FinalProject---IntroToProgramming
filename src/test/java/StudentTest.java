import org.example.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testConstructorAndTitleCase() {
        Address addr = new Address(123, "Decarie Blvd", "Montreal", Address.Province.QC, "J5G9U4");
        Department dept = new Department("computer science");
        Student student = new Student("elisei lutcenko", Student.Gender.MALE, addr, dept);

        assertTrue(student.getStudentId().startsWith("S"));
        assertEquals(7, student.getStudentId().length());
        assertEquals("Elisei Lutcenko", student.getStudentName());
        assertEquals(Student.Gender.MALE, student.getGender());
        assertEquals(addr, student.getAddress());
        assertEquals(dept, student.getDepartment());
        assertTrue(student.getRegisteredCourses().isEmpty());
    }

    @Test
    void testSetStudentNameTitleCase() {
        Address addr = new Address(123, "Decarie Blvd", "Montreal", Address.Province.QC, "J5G9U4");
        Department dept = new Department("math");
        Student student = new Student("nabil idontknowhislastname", Student.Gender.MALE, addr, dept);

        student.setStudentName("nabil idontknowhislastname");
        assertEquals("Nabil Idontknowhislastname", student.getStudentName());
    }

    @Test
    void testRegisterCourse() {
        Address addr = new Address(123, "Decarie Blvd", "Montreal", Address.Province.QC, "J5G9U4");
        Department dept = new Department("computer science");
        Student student = new Student("sarah sunshine", Student.Gender.FEMALE, addr, dept);
        Course course = new Course("programming 1", 3.0, dept);
        course.addAssignment("Assignment 1", 50.0);
        course.addAssignment("Exam 1", 50.0);

        assertTrue(student.registerCourse(course));
        assertTrue(student.getRegisteredCourses().contains(course));
        assertTrue(course.getRegisteredStudents().contains(student));
        assertEquals(1, course.getFinalScores().size());
        assertNull(course.getFinalScores().get(0));
        for (Assignment a : course.getAssignments()) {
            assertEquals(1, a.getScores().size());
            assertNull(a.getScores().get(0));
        }

        // repeated registration returns false
        assertFalse(student.registerCourse(course));
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());

        // null returns false
        assertFalse(student.registerCourse(null));
    }

    @Test
    void testDropCourse() {
        Address addr = new Address(123, "ecarie Blvd", "Montreal", Address.Province.QC, "J5G9U4");
        Department dept = new Department("computer science");
        Student student = new Student("finnegan idontknowhislastname", Student.Gender.MALE, addr, dept);
        Course course = new Course("programming 1", 3.0, dept);
        course.addAssignment("Assignment 1", 100.0);

        // dropping an unregistered course returns false
        assertFalse(student.dropCourse(course));
        assertFalse(student.dropCourse(null));

        student.registerCourse(course);
        assertTrue(student.dropCourse(course));
        assertFalse(student.getRegisteredCourses().contains(course));
        assertFalse(course.getRegisteredStudents().contains(student));
        assertTrue(course.getFinalScores().isEmpty());
        assertTrue(course.getAssignments().get(0).getScores().isEmpty());
    }

    @Test
    void testToSimplifiedStringAndToString() {
        Address addr = new Address(123, "ecarie Blvd", "Montreal", Address.Province.QC, "J5G9U4");
        Department dept = new Department("computer science");
        Student student = new Student("khoi nguyen", Student.Gender.MALE, addr, dept);
        Course course = new Course("discrete math", 3.0, dept);
        student.registerCourse(course);

        String simplified = student.toSimplifiedString();
        assertTrue(simplified.contains(student.getStudentId()));
        assertTrue(simplified.contains("Khoi Nguyen"));
        assertTrue(simplified.contains("Computer Science"));

        String full = student.toString();
        assertTrue(full.contains(student.getStudentId()));
        assertTrue(full.contains(course.getCourseId()));
        assertTrue(full.contains("Discrete Math"));
    }
}