package com.xworkz.institute;

import com.xworkz.institute.trainee.Trainee;
import com.xworkz.institute.Institute;


import java.util.Scanner;

public class InstituteRunner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of trainee details you want to enter");
        int size = sc.nextInt();

        Institute institute = new Institute(size);

        System.out.println("The available trainee slots are " + institute.trainees.length);

        for(int i = 0; i < size; i++){
            Trainee trainee = new Trainee();

            System.out.println("Enter the trainee ID");
            trainee.setTraineeId(sc.nextInt());

            System.out.println("Enter the trainee name");
            trainee.setTraineeName(sc.next());

            System.out.println("Enter the course");
            trainee.setCourse(sc.next());

            System.out.println("Enter the batch");
            trainee.setBatch(sc.next());

            System.out.println("Enter the age");
            trainee.setAge(sc.nextInt());

            System.out.println("Enter the fees");
            trainee.setFees(sc.nextDouble());

            institute.addTrainee(trainee);
        }

        institute.getAllTraineeDetails();

        institute.updateTraineeNameById(1, "Arjun");
        institute.updateCourseById(1, "Java");
        institute.updateBatchById(1, "Morning");
        institute.updateAgeById(1, 24);
        institute.updateFeesById(1, 35000);

        institute.getAllTraineeDetails();

        System.out.println("Enter the id to fetch the trainee name:");
        String name = institute.getTraineeNameById(sc.nextInt());
        System.out.println(name);

        System.out.println("Enter the id to fetch the course:");
        String course = institute.getCourseById(sc.nextInt());
        System.out.println(course);

        System.out.println("Enter the id to fetch the batch:");
        String batch = institute.getCourseById(sc.nextInt());
        System.out.println(batch);

        System.out.println("Enter the id to fetch the age:");
        int age = institute.getAllTraineeDetails(sc.nextInt());
        System.out.println(age);

        System.out.println("Enter the id to fetch the fees:");
        double fees = institute.getCourseById(sc.nextInt());
        System.out.println(fees);

        System.out.println("Is trainee with ID 1 exists:");
        boolean exists = institute.getTraineeNameById(1);
        System.out.println(exists);

        System.out.println("Total trainees added:");
        int total = institute.getAllTraineeDetails();
        System.out.println(total);
    }
}

//public class InstituteRunner {
//    public static void main(String[] args) {
//
//        Trainee trainee1 = new Trainee();
//        trainee1.setTraineeName("Rahul");
//
//        Trainee trainee2 = new Trainee();
//        trainee2.setTraineeName("Sneha");
//
//        Trainee trainee3 = new Trainee();
//        trainee3.setTraineeName("Kiran");
//
//        Trainee trainee4 = new Trainee();
//        trainee4.setTraineeName("Priya");
//
//        Trainee trainee5 = new Trainee();
//        trainee5.setTraineeName("Arjun");
//
//        Trainee trainee6 = new Trainee();
//        trainee6.setTraineeName("Manoj");
//
//        Trainee trainee7 = new Trainee();
//        trainee7.setTraineeName("Deepa");
//
//        Trainee trainee8 = new Trainee();
//        trainee8.setTraineeName("Suresh");
//
//        Trainee trainee9 = new Trainee();
//        trainee9.setTraineeName("Anjali");
//
//        Trainee trainee10 = new Trainee();
//        trainee10.setTraineeName("Ramesh");
//
//        Trainee trainee11 = new Trainee();
//        trainee11.setTraineeName("Kavya");
//
//        Trainee trainee12 = new Trainee();
//        trainee12.setTraineeName("Vikas");
//
//        Trainee trainee13 = new Trainee();
//        trainee13.setTraineeName("Pooja");
//
//        Trainee trainee14 = new Trainee();
//        trainee14.setTraineeName("Naveen");
//
//        Trainee trainee15 = new Trainee();
//        trainee15.setTraineeName("Swati");
//
//        Institute institute = new Institute();
//
//        institute.addTrainee(trainee1);
//        institute.addTrainee(trainee2);
//        institute.addTrainee(trainee3);
//        institute.addTrainee(trainee4);
//        institute.addTrainee(trainee5);
//        institute.addTrainee(trainee6);
//        institute.addTrainee(trainee7);
//        institute.addTrainee(trainee8);
//        institute.addTrainee(trainee9);
//        institute.addTrainee(trainee10);
//        institute.addTrainee(trainee11);
//        institute.addTrainee(trainee12);
//        institute.addTrainee(trainee13);
//        institute.addTrainee(trainee14);
//        institute.addTrainee(trainee15);
//
//        institute.getAllTraineeDetails();
//    }
//}
