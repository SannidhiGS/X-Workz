package com.xworkz.company.company;

import com.xworkz.company.Project;

public class Company {


        Project[] projects = new Project[15];
        int index;

        public boolean addProject(Project project) {
            boolean isAdded = false;

            if (project != null && index < projects.length) {
                projects[index++] = project;
                isAdded = true;
            }
            return isAdded;
        }


        public void getAllProjectDetails(){
            System.out.println("All project details:");
            for(Project project : projects){
                if(project != null){
                    System.out.println("Project ID: " + project.getProjectId());
                    System.out.println("Project Name: " + project.getProjectName());
                    System.out.println("Client: " + project.getClient());
                    System.out.println("Technology: " + project.getTechnology());
                    System.out.println("Budget: " + project.getBudget());
                    System.out.println("Duration: " + project.getDuration() + " months");

                }
            }
        }

        public String updateProjectNameById(int id, String newName){
            if(id != 0){
                for(Project project : projects){
                    if(id == project.getProjectId()){
                        project.setProjectName(newName);
                    }
                }
            }
            return newName;
        }

        public String updateClientById(int id, String newClient){
            if(id != 0){
                for(Project project : projects){
                    if(id == project.getProjectId()){
                        project.setClient(newClient);
                    }
                }
            }
            return newClient;
        }

        public String updateTechnologyById(int id, String newTech){
            if(id != 0){
                for(Project project : projects){
                    if(id == project.getProjectId()){
                        project.setTechnology(newTech);
                    }
                }
            }
            return newTech;
        }

        public double updateBudgetById(int id, double newBudget){
            if(id != 0){
                for(Project project : projects){
                    if(id == project.getProjectId()){
                        project.setBudget(newBudget);
                    }
                }
            }
            return newBudget;
        }

        public int updateDurationById(int id, int newDuration){
            if(id != 0){
                for(Project project : projects){
                    if(id == project.getProjectId()){
                        project.setDuration(newDuration);
                    }
                }
            }
            return newDuration;
        }

        public String getProjectNameById(int id){
            String name = null;
            for(Project project : projects){
                if(id == project.getProjectId()){
                    name = project.getProjectName();
                }
            }
            return name;
        }

        public String getClientById(int id){
            String client = null;
            for(Project project : projects){
                if(id == project.getProjectId()){
                    client = project.getClient();
                }
            }
            return client;
        }

        public String getTechnologyById(int id){
            String tech = null;
            for(Project project : projects){
                if(id == project.getProjectId()){
                    tech = project.getTechnology();
                }
            }
            return tech;
        }

        public double getBudgetById(int id){
            double budget = 0;
            for(Project project : projects){
                if(id == project.getProjectId()){
                    budget = project.getBudget();
                }
            }
            return budget;
        }

        public int getDurationById(int id){
            int duration = 0;
            for(Project project : projects){
                if(id == project.getProjectId()){
                    duration = project.getDuration();
                }
            }
            return duration;
        }

        public boolean isProjectExistById(int id){
            for(Project project : projects){
                if(project != null && project.getProjectId() == id){
                    return true;
                }
            }
            return false;
        }

        public int getTotalProjects(){
            return index;
        }
    }

