package com.xworkz.institute;

import com.xworkz.institute.trainee.Trainee;

public class InstituteRunner {
    public static void main(String[] args) {

        Trainee trainee1 = new Trainee();
        trainee1.setTraineeName("Rahul");

        Trainee trainee2 = new Trainee();
        trainee2.setTraineeName("Sneha");

        Trainee trainee3 = new Trainee();
        trainee3.setTraineeName("Kiran");

        Trainee trainee4 = new Trainee();
        trainee4.setTraineeName("Priya");

        Trainee trainee5 = new Trainee();
        trainee5.setTraineeName("Arjun");

        Trainee trainee6 = new Trainee();
        trainee6.setTraineeName("Manoj");

        Trainee trainee7 = new Trainee();
        trainee7.setTraineeName("Deepa");

        Trainee trainee8 = new Trainee();
        trainee8.setTraineeName("Suresh");

        Trainee trainee9 = new Trainee();
        trainee9.setTraineeName("Anjali");

        Trainee trainee10 = new Trainee();
        trainee10.setTraineeName("Ramesh");

        Trainee trainee11 = new Trainee();
        trainee11.setTraineeName("Kavya");

        Trainee trainee12 = new Trainee();
        trainee12.setTraineeName("Vikas");

        Trainee trainee13 = new Trainee();
        trainee13.setTraineeName("Pooja");

        Trainee trainee14 = new Trainee();
        trainee14.setTraineeName("Naveen");

        Trainee trainee15 = new Trainee();
        trainee15.setTraineeName("Swati");

        Institute institute = new Institute();

        institute.addTrainee(trainee1);
        institute.addTrainee(trainee2);
        institute.addTrainee(trainee3);
        institute.addTrainee(trainee4);
        institute.addTrainee(trainee5);
        institute.addTrainee(trainee6);
        institute.addTrainee(trainee7);
        institute.addTrainee(trainee8);
        institute.addTrainee(trainee9);
        institute.addTrainee(trainee10);
        institute.addTrainee(trainee11);
        institute.addTrainee(trainee12);
        institute.addTrainee(trainee13);
        institute.addTrainee(trainee14);
        institute.addTrainee(trainee15);

        institute.getAllTraineeDetails();
    }
}
