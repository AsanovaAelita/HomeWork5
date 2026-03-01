package org.example.constructor;

public class Classroom {
    private String className;
    private String[] students;


    public Classroom(String className, String[] students) {
        this.className = className;
        this.students = students;
    }


    public String getClassName() {
        return className;
    }

    public String[] getStudents() {
        return students;
    }

}
