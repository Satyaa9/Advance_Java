package com.test.service;

import com.test.dao.DepartmentDAO;
import com.test.dao.DepartmentDAOImpl;
import com.test.entity.Department;
import com.test.entity.Employee;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService{
    private DepartmentDAO departmentDAO = new DepartmentDAOImpl();

    @Override
    public void createDepartment(int id, String name, String hod, List<Employee> emps) {
        Department dept  = new Department(id,name,hod,emps);
        departmentDAO.saveDepartment(dept);
    }

    @Override
    public Department getDepartment(int id) {
        return departmentDAO.getDepartmentById(id);
    }
}
