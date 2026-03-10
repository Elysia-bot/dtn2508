package com.example.Demo.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Integer departmentID;


    @Column(name = "DepartmentName", length = 30,nullable = false, unique = true)
    private String name;


    public Department(int departmentID, String name) {
        this.departmentID = departmentID;
        this.name = name;
    }

    public Department() {
    }

    public int getDepartmentID() {
        return departmentID;
    }

    public String getName() {
        return name;
    }

    public void setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
    }

    public void setName(String name) {
        this.name = name;
    }
}