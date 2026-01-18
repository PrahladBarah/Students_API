package com.example.Student.Management.System.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="students")
public class student {
    @Id
    //id will be out primary key of the student table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //all ids will be generate by hibernate
    private Long id;
    @Column(name = "name")
    private String name;
    private String department;
    private double gpa;
    private int year;

    public student(Long id, String name, String department, double gpa, int year) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.year = year;
    }

    public student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
