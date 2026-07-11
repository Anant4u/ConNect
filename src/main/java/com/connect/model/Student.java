package com.connect.model;

public class Student {

    private int studentId;
    private int userId;
    private String phone;
    private double cgpa;
    private String branch;
    private int passingYear;
    private String resumeUrl;


    public Student() {
    }


    public Student(int userId, String phone, double cgpa, String branch, int passingYear, String resumeUrl) {
        this.userId = userId;
        this.phone = phone;
        this.cgpa = cgpa;
        this.branch = branch;
        this.passingYear = passingYear;
        this.resumeUrl = resumeUrl;
    }


    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }


    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }


    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }


    public int getPassingYear() {
        return passingYear;
    }

    public void setPassingYear(int passingYear) {
        this.passingYear = passingYear;
    }


    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }
}
