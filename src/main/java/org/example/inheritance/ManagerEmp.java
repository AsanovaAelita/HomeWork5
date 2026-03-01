package org.example.inheritance;

public class ManagerEmp  extends Employee2{
    private int teamSize;

    public ManagerEmp(String name, String address, double salary, String jobTitle, int teamSize) {
        super(name, address, salary, jobTitle);
        this.teamSize = teamSize;
    }

    public double calculateBonus() {
        return salary * 0.2 + teamSize * 100;
    }

    public void generatePerformanceReport() {
        System.out.println("Manager " + name + " manages a team of " + teamSize + " people.");
    }

    public void manageProjects() {
        System.out.println("Manager " + name + " is overseeing multiple projects.");
    }
}
