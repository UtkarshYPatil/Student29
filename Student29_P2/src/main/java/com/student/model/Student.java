package com.student.model;

public class Student {
    private int id;
    private String rollNo;
    private String name;
    private String course;
    private String city;

    public Student(int id, String rollNo, String name, String course, String city) {
        this.id = id;
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.city = city;
    }

    public int getId() { return id; }
    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getCity() { return city; }

    @Override
    public String toString() {
        return String.format("%-4d %-8s %-20s %-10s %-12s", id, rollNo, name, course, city);
    }
}
