package com.xworkz.hospital;

import com.xworkz.hospital.constants.Gender;
import com.xworkz.hospital.patient.Patient;

import java.util.Locale;
import java.util.Scanner;

public class HospitalRunner {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the patient details");
        int size = sc.nextInt();

        Hospital hospital = new Hospital(size);
        System.out.println("The patients available are: " + hospital.patients.length);

        for (int i = 0; i < size; i++) {
            Patient patient = new Patient();

            System.out.println("Enter the patient Id: ");
            int patientId = sc.nextInt();
            patient.setPatientId(patientId);

            System.out.println("Enter the patient name: ");
            String patientName = sc.next();
            patient.setPatientName(patientName);

            System.out.println("Enter the patient age: ");
            int age = sc.nextInt();
            patient.setAge(age);


            System.out.println("Enter the patient gender:");
            //String gender = sc.next();
            String gender=Gender.MALE.toString();
            //patient.setGender(Gender.valueOf(gender.toUpperCase()));//male or female
            patient.setGender(sc.next().toUpperCase());
            hospital.addPatient(patient);
        }
        hospital.getAllPatientDetails();
        System.out.println("enter  the name to fetch the gender");
       String gender = hospital.getGenderByName(sc.next());
        System.out.println(gender);
    }
}


//        Patient patient=new Patient();
//        patient.setPatientId(1);
//        patient.setAge(30);
//        patient.setPatientName("Stean");
//        patient.setDisease("Fever");
//        Patient patient1=new Patient();
//        patient1.setPatientId(2);
//        patient1.setAge(60);
//        patient1.setPatientName("Jack");
//        patient1.setDisease("Cough");
//
//        Patient patient2=new Patient();
//        patient2.setPatientId(3);
//        patient2.setAge(80);
//        patient2.setPatientName("Stean");
//        patient2.setDisease("Comman Cold");
//

//        hospital.addPatient(patient);
//        hospital.addPatient(patient1);
//        hospital.addPatient(patient2);


