package com.test.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Department {
    @Id
    private int id;

    private String d_name;
    private String hodName;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "dept_id")
    private List<Employee> emps;

    //default constructor
    public Department(){

    }

    public Department(int id , String d_name , String hodName , List<Employee> emps){
            this.id = id;
            this.d_name = d_name;
            this.hodName = hodName;
            this.emps = emps;
    }

    //setter & getter for all

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getD_name() {
        return d_name;
    }

    public void setD_name(String d_name) {
        this.d_name = d_name;
    }

    public String getHodName() {
        return hodName;
    }

    public void setHodName(String hodName) {
        this.hodName = hodName;
    }

    public List<Employee> getEmps() {
        return emps;
    }

    public void setEmps(List<Employee> emps) {
        this.emps = emps;
    }
}
