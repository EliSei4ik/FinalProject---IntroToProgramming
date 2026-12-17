import org.example.Department;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {

    @Test
    void testIsDepartmentNameValid() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertTrue(Department.isDepartmentNameValid("math and physics"));
        assertFalse(Department.isDepartmentNameValid("CS101"));
        assertFalse(Department.isDepartmentNameValid("Math & Science"));
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid("   "));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    void testConstructorValidAndInvalid() {
        Department invalid = new Department("Invalid123");
        assertNull(invalid.getDepartmentId());
        assertNull(invalid.getDepartmentName());

        Department d1 = new Department("computer science");
        Department d2 = new Department("mathematics");

        assertNotNull(d1.getDepartmentId());
        assertTrue(d1.getDepartmentId().startsWith("D"));
        assertEquals(3, d1.getDepartmentId().length());
        assertEquals("Computer Science", d1.getDepartmentName());
        assertNotEquals(d1.getDepartmentId(), d2.getDepartmentId());
    }

    @Test
    void testSetDepartmentName() {
        Department dept = new Department("cosmology");
        assertEquals("Cosmology", dept.getDepartmentName());

        dept.setDepartmentName("applied chemistry");
        assertEquals("Applied Chemistry", dept.getDepartmentName());

        // if a name is invalid it should keep the previous dpt name
        dept.setDepartmentName("Chem 202");
        assertEquals("Applied Chemistry", dept.getDepartmentName());
    }

    @Test
    void testEqualsAndToString() {
        Department d1 = new Department("physics");
        Department d2 = new Department("physics");

        assertNotEquals(d1, d2); // test if IDs are auto generated and are different
        assertTrue(d1.toString().contains("Physics"));
    }
}