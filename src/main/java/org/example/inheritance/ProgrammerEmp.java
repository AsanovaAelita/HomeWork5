package org.example.inheritance;

public class ProgrammerEmp extends Employee2{
    private int completedTasks;

    public ProgrammerEmp(String name, String address, double salary, String jobTitle, int completedTasks) {
        super(name, address, salary, jobTitle);
        this.completedTasks = completedTasks;
    }

    public double calculateBonus() {
        return salary * 0.1 + completedTasks * 50;
    }

    public void generatePerformanceReport() {
        System.out.println("Programmer " + name + " has completed " + completedTasks + " tasks.");
    }

    public void manageProjects() {
        System.out.println("Programmer " + name + " works on assigned modules.");
    }
}
