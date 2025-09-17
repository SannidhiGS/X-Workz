package com.xworkz.medical;

public class MedicalRunner {
    public static void main(String[] args) {
        MedicalRecord record = new ApolloRecordsImpl();
        record.addReport();
        record.viewHistory();
        record.deleteRecord();
    }
}
