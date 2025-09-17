package com.xworkz.medical.impl;

import com.xworkz.medical.MedicalRecord;

public class ApolloRecordsImpl implements MedicalRecord {

    @Override
    public void addReport() {
        System.out.println("Adding medical report in Apollo Records...");
    }

    @Override
    public void viewHistory() {
        System.out.println("Viewing medical history in Apollo Records...");
    }

    @Override
    public void deleteRecord() {
        System.out.println("Deleting medical record in Apollo Records...");
    }
}
