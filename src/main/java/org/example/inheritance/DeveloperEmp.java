package org.example.inheritance;

public class DeveloperEmp extends Employee2{
    private String programmingLanguage;

    public DeveloperEmp(String name, String address, double salary, String jobTitle, String programmingLanguage) {
        super(name, address, salary, jobTitle);
        this.programmingLanguage = programmingLanguage;
    }

    public double calculateBonus() {
        return salary * 0.15;
    }

    public void generatePerformanceReport() {
        System.out.println("Developer " + name + " writes code in " + programmingLanguage);
    }

    public void manageProjects() {
        System.out.println("Developer " + name + " contributes to project development.");
    }
}
