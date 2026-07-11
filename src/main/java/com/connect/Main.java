package com.connect;

import com.connect.model.User;
import com.connect.service.UserService;
import com.connect.model.Student;
import com.connect.service.StudentService;

import java.util.Scanner;

public class Main
{

    public static void main(String[] args)
    {

        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();
        StudentService studentService = new StudentService();


        while(true)
        {

            System.out.println("\n====================");
            System.out.println("       ConNect");
            System.out.println("====================");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            scanner.nextLine();


            switch(choice)
            {


                case 1:

                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();


                    System.out.print("Enter phone: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = scanner.nextDouble();

                    scanner.nextLine();


                    System.out.print("Enter branch: ");
                    String branch = scanner.nextLine();


                    System.out.print("Enter passing year: ");
                    int passingYear = scanner.nextInt();

                    scanner.nextLine();


                    System.out.print("Enter resume URL: ");
                    String resumeUrl = scanner.nextLine();



                    User user = new User(
                            name,
                            email,
                            password
                    );


                    Student student = new Student(
                            0,
                            phone,
                            cgpa,
                            branch,
                            passingYear,
                            resumeUrl
                    );


                    if(userService.register(user, student))
                    {

                        System.out.println("Registration Successful!");

                    }
                    else
                    {

                        System.out.println("Registration Failed!");

                    }


                    break;


                case 2:

                    System.out.print("Enter email: ");
                    String loginEmail = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String loginPassword = scanner.nextLine();

                    User loggedInUser = userService.login(loginEmail, loginPassword);

                    if (loggedInUser != null)
                    {

                        System.out.println("Welcome " + loggedInUser.getName());

                        while(true)
                        {

                            System.out.println("\n===== Dashboard =====");
                            System.out.println("1. View Profile");
                            System.out.println("2. Logout");

                            System.out.print("Enter choice: ");

                            int dashboardChoice = scanner.nextInt();
                            scanner.nextLine();


                            switch(dashboardChoice)
                            {

                                case 1:

                                    Student studentProfile =
                                            studentService.getStudentProfile(
                                                    loggedInUser.getUserId()
                                            );


                                    if(studentProfile != null)
                                    {

                                        System.out.println("\n===== MY PROFILE =====");

                                        System.out.println("Name : " + loggedInUser.getName());
                                        System.out.println("Email : " + loggedInUser.getEmail());
                                        System.out.println("Phone : " + studentProfile.getPhone());
                                        System.out.println("CGPA : " + studentProfile.getCgpa());
                                        System.out.println("Branch : " + studentProfile.getBranch());
                                        System.out.println("Passing Year : " + studentProfile.getPassingYear());
                                        System.out.println("Resume : " + studentProfile.getResumeUrl());

                                    }
                                    else
                                    {

                                        System.out.println("Profile not found!");

                                    }

                                    break;


                                case 2:

                                    System.out.println("Logging out...");
                                    break;


                                default:

                                    System.out.println("Invalid choice!");

                            }

                            if(dashboardChoice == 2)
                            {
                                break;
                            }

                        }

                    }

                    break;



                case 3:

                    System.out.println("Thank you for using ConNect!");
                    scanner.close();
                    System.exit(0);


                default:

                    System.out.println("Invalid choice!");

            }
        }
    }
}