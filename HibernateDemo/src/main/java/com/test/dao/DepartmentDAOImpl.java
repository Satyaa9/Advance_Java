package com.test.dao;

import com.test.entity.Department;
import com.test.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DepartmentDAOImpl implements DepartmentDAO {
    @Override
    public void saveDepartment(Department department) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(department);

        tx.commit();
        session.close();
    }

    @Override
    public Department getDepartmentById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Department dept = session.get(Department.class , id);

        session.close();
        return dept;
    }
}
