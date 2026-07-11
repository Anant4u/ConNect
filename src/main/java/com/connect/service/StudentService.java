package com.connect.service;

import com.connect.dao.StudentDAO;
import com.connect.model.Student;

public class StudentService
{

    private StudentDAO studentDAO;


    public StudentService()
    {

        studentDAO = new StudentDAO();

    }
    public Student getStudentProfile(int userId)
    {

        return studentDAO.getStudentByUserId(userId);

    }

}
