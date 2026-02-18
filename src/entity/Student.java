package entity;

import util.IdGenerator;

public class Student extends Person{

    private String email;
    private String batch;
    private boolean active;

    public Student(String firstName, String lastName, String email,String batch,boolean active){
        super(IdGenerator.getNextStudentId(),firstName,lastName);
        this.email = email;
        this.batch = batch;
        this.active = active;
    }
    public Student(String firstName, String lastName,String batch,boolean active ) {
        super(IdGenerator.getNextStudentId(),firstName,lastName);
        this.batch = batch;
        this.active = active;
    }

    @Override
    public String getDisplayName(){
        return "Student's Full Name is: " + this.getFirstName() + " " + this.getLastName();
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + this.getId() + '\'' +
                "firstName='" + this.getFirstName() + '\'' +
                "lastName='" + this.getLastName() + '\'' +
                "email='" + email + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + active +
                '}';
    }


    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
