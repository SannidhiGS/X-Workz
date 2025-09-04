package com.xworkz.hospital;

import com.xworkz.hospital.patient.Patient;

public class HospitalRunner {
    public static void main(String args[]){
        Patient patient=new Patient();
        patient.setPatientId(1);
        patient.setAge(30);
        patient.setPatientName("Stean");
        patient.setDisease("Fever");

        Patient patient1=new Patient();
        patient1.setPatientId(2);
        patient1.setAge(60);

        Patient patient2=new Patient();
        patient2.setPatientId(3);
        patient2.setAge(80);

        Hospital hospital=new Hospital();
        hospital.addPatient(patient);
        hospital.addPatient(patient1);
        hospital.addPatient(patient2);

        hospital.getAllPatientDetails();

        hospital.updatePatientByID(80,2);
        hospital.updateDiseaseByName("Stean");
        hospital.getAllPatientDetails();
    }
}
