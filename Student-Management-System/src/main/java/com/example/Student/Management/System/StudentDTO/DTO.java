package com.example.Student.Management.System.StudentDTO;

public class DTO {

    private Long id;
    private String name;
    private String department;
    private double gpa;
    private int year;

    // No-args constructor (required by Spring/Jackson)
    public DTO() {
    }

    // All-args constructor
    public DTO(Long id, String name, String department, double gpa, int year) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.year = year;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
