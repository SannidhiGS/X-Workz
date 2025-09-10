package com.xworkz.hospital;

import com.xworkz.hospital.constants.Gender;
import com.xworkz.hospital.patient.Patient;

public class Hospital {

//    Patient[] patients =new Patient[3];
    public Hospital(int size){
         patients =new Patient[size];
    }
    Patient[] patients;
    int index;
    public boolean addPatient(Patient patient){
        boolean isPatientAdded=false;
//        int index=0;
        if(patient!=null){
            patients[index++]=patient;
            isPatientAdded=true;
        }
        else{
            System.out.println("The name not added");
        }
        return isPatientAdded;
    }


    public void getAllPatientDetails(){
        System.out.println("The lists of patient are: ");
        for(Patient patient:patients){
            System.out.println("The patient id is "+patient.getPatientId());
            System.out.println("The patient age is: "+patient.getAge());
            System.out.println("The patient  name: "+patient.getPatientName());
            System.out.println("The patient gender is:"+patient.getGender());

            //System.out.println("The patient  are "+patient.getDisease());
            System.out.println("----------------------------------------------");
        }
    }

    public boolean updatePatientByID(int updatedAge,int existingID){
        boolean updateAge=false;

        for(Patient patient:this.patients){
            patient.setAge(updatedAge);
            if(patient.getPatientId()==existingID){
                patient.setAge(updatedAge);
                updateAge=true;
            }
        }
        if(updateAge==false){
            System.out.println("Patient id not exist");
        }
        return updateAge;
    }

    public String updateDiseaseByName(String patientName){
        String disease=null;
        for(Patient patient:this.patients){
            if(patient.getDisease()==patientName){
                disease=patient.getPatientName();
            }
        }
        return patientName;
    }

    public String getGenderByName(String patientName){
        //String gender=null;
        String gender=null;
        for(Patient patient:patients){
            if(patient.getPatientName().equals(patientName)){
               // gender=patient.getGender();
               gender=patient.getGender();

            }
        }
        //return gender;
        return gender;
    }


}
