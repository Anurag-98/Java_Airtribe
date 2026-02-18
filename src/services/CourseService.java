package services;

import entity.Course;
import exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courseList = new ArrayList<Course>();

    public void addCourse(Course course){
        courseList.add(course);
    }

    public Course getCourseById(int id){
        for(Course c: courseList){
            if(c.getId() == id){
                //System.out.println(c.toString());
                return c;
            }
        }
        throw new EntityNotFoundException("No Course exist with id: " + id);
    }

    public void activateCourse(int id){
        for(Course c: courseList){
            if(c.getId() == id ){
                if(!c.isActive()) {
                    c.setActive(true);
                    System.out.println("Course with id: " + id + " Activated");
                }else{
                    System.out.println("Course with id: " + id + " ,is already active");
                }
                return;
            }
        }
        throw new EntityNotFoundException("No Course exist with id: " + id);
    }

    public void deactivateCourse(int id){
        for(Course c: courseList){
            if(c.getId() == id ){
                if(c.isActive()) {
                    c.setActive(false);
                    System.out.println("Course with id: " + id + " Deactivated");
                }else{
                    System.out.println("Course with id: " + id + " ,is already deactivated");
                }
                return;
            }
        }
        throw new EntityNotFoundException("No Course exist with id: " + id);
    }

    public void viewAllCourses(){
        if(!courseList.isEmpty()){
            for(Course c: courseList){
                String courseInfo = c.toString();
                System.out.println(courseInfo);
            }
        }else{
            System.out.println("No Courses Exist in System");
        }

    }
}
