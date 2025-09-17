package com.xworkz.company;

import com.xworkz.company.company.Company;

import java.util.Scanner;

public class CompanyRunner {

        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number of project details you want to enter");
            int size = sc.nextInt();

            Company company = new Company(size);

            System.out.println("The available project slots are " + company.projects.length);

            for(int i = 0; i < size; i++){
                Project project = new Project();

                System.out.println("Enter the project ID");
                project.setProjectId(sc.nextInt());

                System.out.println("Enter the project name");
                project.setProjectName(sc.next());

                System.out.println("Enter the client name");
                project.setClient(sc.next());

                System.out.println("Enter the technology used");
                project.setTechnology(sc.next());

                System.out.println("Enter the budget");
                project.setBudget(sc.nextDouble());

                System.out.println("Enter the duration (in months)");
                project.setDuration(sc.nextInt());

                company.addProject(project);
            }

            company.getAllProjectDetails();

            company.updateProjectNameById(1, "AlphaCRM");
            company.updateClientById(1, "Infosys");
            company.updateTechnologyById(1, "Java");
            company.updateBudgetById(1, 500000.00);
            company.updateDurationById(1, 12);

            company.getAllProjectDetails();

            System.out.println("Enter the id to fetch the project name:");
            String projectName = company.getProjectNameById(sc.nextInt());
            System.out.println(projectName);

            System.out.println("Enter the id to fetch the client:");
            String client = company.getClientById(sc.nextInt());
            System.out.println(client);

            System.out.println("Enter the id to fetch the technology:");
            String tech = company.getTechnologyById(sc.nextInt());
            System.out.println(tech);

            System.out.println("Enter the id to fetch the budget:");
            double budget = company.getBudgetById(sc.nextInt());
            System.out.println(budget);

            System.out.println("Enter the id to fetch the duration:");
            int duration = company.getDurationById(sc.nextInt());
            System.out.println(duration);

            System.out.println("Is project with ID 1 exists:");
            boolean exists = company.isProjectExistById(1);
            System.out.println(exists);

            System.out.println("Total projects added:");
            int total = company.getTotalProjects();
            System.out.println(total);
        }
}



