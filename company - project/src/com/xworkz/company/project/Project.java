package com.xworkz.company.project;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
public class Project {
    private int projectId;
    private String projectName;
    private String client;
    private String technology;
    private double budget;
    private int duration;
}
