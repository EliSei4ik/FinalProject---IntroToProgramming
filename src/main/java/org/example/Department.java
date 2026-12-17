package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import util.Util;

@Getter
@ToString
@EqualsAndHashCode

/**
 * Class containing everything regarding the format and validity of a Department name input.
 * @author Elisei Lutcenko
 * @version 1.1
 */

public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 1;

    /**
     * definition, format and propreties of a department
     * @param departmentName The name of the department
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * formats the department name to title case
     * @param departmentName The name of the department
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char ch = departmentName.charAt(i);
            if (!Character.isLetter(ch) && ch != ' ') {
                return false;
            }
        }
        return true;
    }
}
