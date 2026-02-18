package services;

import entity.Enrollment;
import entity.Student;
import enums.EnrollmentStatus;
import exception.DuplicateEntityException;
import exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollmentList= new ArrayList<Enrollment>();
    private final StudentService studentSvc;
    private final CourseService courseSvc;

    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {
        this.studentSvc = studentService;
        this.courseSvc = courseService;
    }

    public void viewStudentEnrollments(int id){
        studentSvc.getStudentById(id);
        boolean enrollmentExists = false;
        for(Enrollment e : enrollmentList){
            if(e.getStudentId() == id){
                System.out.println(e.toString());
                enrollmentExists = true;
            }
        }
        if(!enrollmentExists){
            System.out.println("No Enrollments Exist For Student with id: " + id);
        }
    }

    public void changeEnrollmentStatus(int eId,EnrollmentStatus status){
        for(Enrollment e : enrollmentList){
            if(e.getId() == eId){
                if(e.getEnrollmentStatus() == status){
                    System.out.println("The Status of Enrollment with id: " + eId + " is already " + status);
                }else{
                    e.setEnrollmentStatus(status);
                    System.out.println("The Status of Enrollment with id: " + eId +" successfully changed to " + status);
                }
                return;
            }
        }
        throw new EntityNotFoundException("No Such Enrollment Exist with id: " + eId);
    }

    public void enrollStudentInCourse(int studentId,int courseId){
        studentSvc.getStudentById(studentId);
        courseSvc.getCourseById(courseId);

        for(Enrollment e: enrollmentList){
            if(e.getStudentId() == studentId && e.getCourseId() == courseId){
                throw new DuplicateEntityException("Student with id: " + studentId + " is already enrolled in course id: " + courseId);
            }
        }
        Enrollment newEntry = createEnrollmentHelper(studentId,courseId);
        enrollmentList.add(newEntry);
        System.out.println("Student id: " + studentId + " Enrolled Successfully for Course id: " + courseId);

    }

    public Enrollment createEnrollmentHelper(int studentId,int courseId){
        return new Enrollment(studentId,courseId);
    }
}
