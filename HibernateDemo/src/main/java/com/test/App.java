package com.test;

import com.test.entity.Department;
import com.test.entity.Employee;
import com.test.service.DepartmentService;
import com.test.service.DepartmentServiceImpl;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args){
        DepartmentService service = new DepartmentServiceImpl();

//        List<Employee> emps = new ArrayList<>();
//        emps.add(new Employee(5,"Yash"));
//      emps.add(new Employee(4,"Vaibhav"));
//
//        service.createDepartment(103,"BCA","Shubham",emps);

        DepartmentService d1 = new DepartmentServiceImpl();
        Department dep1 = d1.getDepartment(101);
        System.out.println(dep1.getD_name());
        System.out.println(dep1.getHodName());


        System.out.println("Data saved sucesfully");
    }

}
