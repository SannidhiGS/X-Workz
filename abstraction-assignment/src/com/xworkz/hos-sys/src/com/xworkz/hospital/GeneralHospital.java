package com.xworkz.hospital;

public class GeneralHospital implements HospitalAppointment {

    @Override
    public void bookAppointment() {
        System.out.println("General Hospital: Booking appointment with a general physician.");
    }

    @Override
    public void cancelAppointment() {
        System.out.println("General Hospital: Cancelling the appointment.");
    }

    @Override
    public void viewDoctorDetails() {
        System.out.println("General Hospital: Viewing general physician's details.");
    }
}

