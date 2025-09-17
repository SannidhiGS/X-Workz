package com.xworkz.hospital;

public class SpecialtyClinic implements HospitalAppointment {

    @Override
    public void bookAppointment() {
        System.out.println("Specialty Clinic: Booking appointment with a specialist doctor.");
    }

    @Override
    public void cancelAppointment() {
        System.out.println("Specialty Clinic: Cancelling the specialist appointment.");
    }

    @Override
    public void viewDoctorDetails() {
        System.out.println("Specialty Clinic: Viewing specialist doctor's profile.");
    }
}

