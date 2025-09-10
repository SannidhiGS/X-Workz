package com.xworkz.institute.trainee;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class Trainee {
    private int traineeId;
    private String traineeName;
    private String course;
    private String batch;
    private int age;
    private double fees;
}

