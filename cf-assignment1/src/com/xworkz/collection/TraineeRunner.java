package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class TraineeRunner {
    public static void main(String[] args) {

        List<Trainee> trainees=new ArrayList<>();

        trainees.add(new Trainee(1,"Riya","Java Fullstack","Rishan"));
        trainees.add(new Trainee(2,"Siya","Java Fullstack","diraj"));
        trainees.add(new Trainee(3,"Honey","Java Fullstack","Rishan"));
        trainees.add(new Trainee(4,"Monika","Java Fullstack","divin"));
        trainees.add(new Trainee(5,"Vindya","Cloud Computing","Rishan"));
        trainees.add(new Trainee(6,"Diya","Java Fullstack","Rishan"));
        trainees.add(new Trainee(7,"Riya","Java Fullstack","Rishan"));
        trainees.add(new Trainee(8,"Surya","Java Fullstack","Kiran"));
        trainees.add(new Trainee(9,"navya","Java Fullstack","arman"));
        trainees.add(new Trainee(10,"divin","Java Fullstack","Rishan"));
        trainees.add(new Trainee(11,"sandhya","Java Fullstack","Rishan"));
        trainees.add(new Trainee(12,"Sannidhi","Java Fullstack","Rishan"));
        trainees.add(new Trainee(13,"Yashsu","Java Fullstack","Sundarlal"));
        trainees.add(new Trainee(14,"Tanu","Java Fullstack","Rishan"));
        trainees.add(new Trainee(15,"Haripriya","Java Fullstack","Rishan"));
        trainees.add(new Trainee(16,"Riya","Java Fullstack","Rishan"));
        trainees.add(new Trainee(17,"suvarna","Java Fullstack","Rishan"));
        trainees.add(new Trainee(18,"deepak","Java Fullstack","Rishan"));
        trainees.add(new Trainee(19,"niharika","Java Fullstack","Rishan"));
        trainees.add(new Trainee(20,"ganga","Java Fullstack","Rishan"));

        for(Object trainee:trainees){
            System.out.println("Details "+trainee);
        }
    }
}
