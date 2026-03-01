package org.example.inheritance;

public abstract class Employee2 {
    protected String name;
    protected String address;
    protected double salary;
    protected String jobTitle;

    public Employee2(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    public abstract double calculateBonus();
    public abstract void generatePerformanceReport();
    public abstract void manageProjects();

    public void displayInfo() {
        System.out.println(jobTitle + ": " + name + ", " + address + ", Salary: " + salary);
    }
}
