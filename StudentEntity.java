package com.sts_CRUD.DB.Project.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int studentId;

    @Column
    private String firstName; // ✅ First Name

    @Column
    private String lastName;  // ✅ Last Name

    @Column
    private String course;

    @Column
    private String batch;

    @Column
    private String regNo;

    @Column
    private String phoneNo;   // ✅ Phone Number

    @Column
    private LocalDate dob;    // ✅ Date of Birth

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] photo;     // ✅ Photo

    // ----- Getters and Setters -----

    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    public String getBatch() {
        return batch;
    }
    public void setBatch(String batch) {
        this.batch = batch;
    }

    public String getRegNo() {
        return regNo;
    }
    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getPhoneNo() {
        return phoneNo;
    }
    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public LocalDate getDob() {
        return dob;
    }
    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public byte[] getPhoto() {
        return photo;
    }
    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }
}
