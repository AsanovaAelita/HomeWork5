package org.example.inheritance;

public class EmployeePerson extends Person {
    private String employeeId;
    private String jobTitle;

    public EmployeePerson(String firstName, String lastName, String employeeId, String jobTitle) {
        super(firstName, lastName);
        this.employeeId = employeeId;
        this.jobTitle = jobTitle;
    }

    public String getLastName() {
        return super.getLastName() + " (" + jobTitle + ")";
    }

    public String getEmployeeId() {
        return employeeId;
    }
}
