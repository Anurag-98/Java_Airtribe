package entity;

import enums.EnrollmentStatus;
import util.IdGenerator;

import java.time.LocalDate;

public class Enrollment {

    private final int id, studentId, courseId;
    private final LocalDate enrollmentDate;
    private EnrollmentStatus enrollmentStatus;

    public Enrollment( int studentId,int courseId){
        this.id = IdGenerator.getNextEnrollmentId();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = LocalDate.now();
        this.enrollmentStatus = EnrollmentStatus.ACTIVE;
    }

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public EnrollmentStatus getEnrollmentStatus() {
        return enrollmentStatus;
    }

    public void setEnrollmentStatus(EnrollmentStatus enrollmentStatus) {
        this.enrollmentStatus = enrollmentStatus;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", courseId=" + courseId +
                ", enrollmentDate=" + enrollmentDate +
                ", enrollmentStatus=" + enrollmentStatus +
                '}';
    }
}
