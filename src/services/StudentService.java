package services;

import entity.Student;
import exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> studentList = new ArrayList<Student>();

    public void addStudent(Student student){
        studentList.add(student);
    }

    public Student getStudentById(int id){
        for(Student s: studentList){
            if(s.getId() == id){
                System.out.println(s.toString());
                return s;
            }
        }
        throw new EntityNotFoundException("No Student exist with id: " + id);

    }

    public void deactivateStudent(int id){
        for(Student s: studentList){
            if(s.getId() == id && s.isActive()){
                s.setActive(false);
                return;
            }
        }
        throw new EntityNotFoundException("No Active Student exist with id: " + id);
    }

    public void listAllStudents(){
        if(!studentList.isEmpty()){
            for(Student s: studentList){
                String studentInfo = s.toString();
                System.out.println(studentInfo);
            }
        }else{
            System.out.println("No Students Exist in System");
        }

    }

}
