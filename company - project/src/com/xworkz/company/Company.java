package com.xworkz.company;

import com.xworkz.company.project.Project;

public class Company {
    Project[] projects = new Project[20];
    int index;

    public boolean addProject(Project project) {
        boolean isValid = false;
        if (project != null && index < projects.length) {
            projects[index++] = project;
            isValid = true;
        } else {
            System.out.println("Project is not valid or array is full");
        }
        return isValid;
    }

    public void getAllProjectDetails() {
        for (Project project : projects) {
            if (project != null) {
                System.out.println("Project Name: " + project.getProjectName());
            }
        }
    }
}
