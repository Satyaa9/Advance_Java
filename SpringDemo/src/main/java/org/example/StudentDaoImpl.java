package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements StudentDao {
    public void addStudent(Student student) {
        String q = "insert into users (name) values(?)";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(q);) {

            ps.setString(1, student.getName());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

//    @Override
//    public List<Student> getAllStudent() {
//        List<Student> students = new ArrayList<>();
//        String q = "select id,name from users";
//
//        try (
//                Connection con = DBUtil.getConnection();
//                PreparedStatement ps = con.prepareStatement(q);
//                ResultSet rs = ps.executeQuery()
//                ){
//            while (rs.next()){
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//
//                Student student = new Student(id,name);
//                students.add(student);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return students;
//    }
//}
