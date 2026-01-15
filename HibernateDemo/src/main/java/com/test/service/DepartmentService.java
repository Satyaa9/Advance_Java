package com.test.service;

import com.test.entity.Department;
import com.test.entity.Employee;

import java.util.List;

public interface DepartmentService {
    void createDepartment(int id , String name , String hod , List<Employee> emps);
    Department getDepartment(int id);
}
