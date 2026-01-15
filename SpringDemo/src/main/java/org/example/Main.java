package org.example;


import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentDao studentService = new StudentDaoImpl();

        Student student = new Student(2,"samir");

        studentService.addStudent(student);

    }
//        List<Student> students = studentService.getAllStudent();
//
//        if(students.isEmpty()){
//            System.out.println("no student fount");
//        }else {
//            for (Student student : students){
//                System.out.println(student.getId() + " " + student.getName());
//            }
//        }
//    }

}