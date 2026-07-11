package com.connect.dao;

import com.connect.database.DBconnection;
import com.connect.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO
{

    public boolean registerStudent(Student student)
    {

        boolean status = false;

        String query = "INSERT INTO student(user_id, phone, cgpa, branch, passing_year, resume_url) VALUES(?,?,?,?,?,?)";

        try
        {

            Connection connection = DBconnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, student.getUserId());
            ps.setString(2, student.getPhone());
            ps.setDouble(3, student.getCgpa());
            ps.setString(4, student.getBranch());
            ps.setInt(5, student.getPassingYear());
            ps.setString(6, student.getResumeUrl());

            int result = ps.executeUpdate();

            if(result > 0)
            {
                status = true;
            }

            ps.close();
            connection.close();

        } catch(Exception e)
        {
            e.printStackTrace();
        }

        return status;

    }

    public Student getStudentByUserId(int userId) {

        Student student = null;

        String query = "SELECT * FROM student WHERE user_id = ?";

        try {

            Connection connection = DBconnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, userId);

            var resultSet = ps.executeQuery();

            if(resultSet.next())
            {

                student = new Student();

                student.setStudentId(resultSet.getInt("student_id"));
                student.setUserId(resultSet.getInt("user_id"));
                student.setPhone(resultSet.getString("phone"));
                student.setCgpa(resultSet.getDouble("cgpa"));
                student.setBranch(resultSet.getString("branch"));
                student.setPassingYear(resultSet.getInt("passing_year"));
                student.setResumeUrl(resultSet.getString("resume_url"));

            }

            ps.close();
            connection.close();

        } catch(Exception e)
        {

            e.printStackTrace();

        }

        return student;
    }

}
