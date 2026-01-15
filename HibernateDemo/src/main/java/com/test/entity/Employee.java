package com.test.entity;

import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    private int id;

    private String empName;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Employee(){

    }

    public Employee(int id , String empName){
        this.id = id;
        this.empName = empName;
    }

}
