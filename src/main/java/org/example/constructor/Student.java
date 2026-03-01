package org.example.constructor;

public class Student {

    private int studentId;
    private String studentName;
    private double grade;


    public Student() {
        // Используем constructor chaining, вызывая параметризованный конструктор с значениями по умолчанию
        this(0, "Unknown", 0.0);
    }


    public Student(int studentId, String studentName, double grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getGrade() {
        return grade;
    }

}
