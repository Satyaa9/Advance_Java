package com.test.dao;

import com.test.entity.Department;

public interface DepartmentDAO {
    void saveDepartment(Department department);
    Department getDepartmentById(int id);
}
