package org.example.encapsulation;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private int student_id;
    private String student_name;
    private List<Double> grades;


    public Student() {
        grades = new ArrayList<>();
    }


    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }


    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }


    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("Grade " + grade + " added successfully.");
        } else {
            System.out.println("Invalid grade: " + grade + ". Must be between 0 and 100.");
        }
    }


    public List<Double> getGrades() {
        return new ArrayList<>(grades); // Return a copy to prevent external modification
    }
}
