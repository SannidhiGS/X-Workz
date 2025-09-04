package com.xworkz.company;

import com.xworkz.company.project.Project;

public class CompanyRunner {
    public static void main(String[] args) {

        Project project1 = new Project();
        project1.setProjectName("Banking System");

        Project project2 = new Project();
        project2.setProjectName("E-Commerce Website");

        Project project3 = new Project();
        project3.setProjectName("Mobile Wallet App");

        Project project4 = new Project();
        project4.setProjectName("Hospital Management");

        Project project5 = new Project();
        project5.setProjectName("School ERP");

        Project project6 = new Project();
        project6.setProjectName("Inventory System");

        Project project7 = new Project();
        project7.setProjectName("Library Management");

        Project project8 = new Project();
        project8.setProjectName("Chat Application");

        Project project9 = new Project();
        project9.setProjectName("Food Delivery App");

        Project project10 = new Project();
        project10.setProjectName("Ride Booking App");

        Project project11 = new Project();
        project11.setProjectName("Portfolio Website");

        Project project12 = new Project();
        project12.setProjectName("Hotel Reservation System");

        Project project13 = new Project();
        project13.setProjectName("Payroll Management");

        Project project14 = new Project();
        project14.setProjectName("CRM Software");

        Project project15 = new Project();
        project15.setProjectName("Weather Forecast App");

        Project project16 = new Project();
        project16.setProjectName("Movie Ticket Booking");

        Project project17 = new Project();
        project17.setProjectName("Fitness Tracker");

        Project project18 = new Project();
        project18.setProjectName("Smart Home System");

        Project project19 = new Project();
        project19.setProjectName("Travel Planner");

        Project project20 = new Project();
        project20.setProjectName("Online Exam Portal");

        Company company = new Company();

        company.addProject(project1);
        company.addProject(project2);
        company.addProject(project3);
        company.addProject(project4);
        company.addProject(project5);
        company.addProject(project6);
        company.addProject(project7);
        company.addProject(project8);
        company.addProject(project9);
        company.addProject(project10);
        company.addProject(project11);
        company.addProject(project12);
        company.addProject(project13);
        company.addProject(project14);
        company.addProject(project15);
        company.addProject(project16);
        company.addProject(project17);
        company.addProject(project18);
        company.addProject(project19);
        company.addProject(project20);

        company.getAllProjectDetails();
    }
}
