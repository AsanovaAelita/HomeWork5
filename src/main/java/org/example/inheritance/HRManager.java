package org.example.inheritance;

public class HRManager extends Employee{
    public HRManager(double salary) {
        super(salary);
    }

    public void work() {
        System.out.println("HR Manager is managing human resources");
    }

    public void addEmployee(String name) {
        System.out.println("Adding new employee: " + name);
    }
}

