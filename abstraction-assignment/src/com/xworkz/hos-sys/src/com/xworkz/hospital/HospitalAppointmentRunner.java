package com.xworkz.hospital;
public class HospitalAppointmentRunner {
    public static void main(String[] args) {

        HospitalAppointment general = new GeneralHospital();
        HospitalAppointment specialty = new SpecialtyClinic();

        System.out.println("=== General Hospital Appointment ===");
        general.bookAppointment();
        general.cancelAppointment();
        general.viewDoctorDetails();

        System.out.println("\n=== Specialty Clinic Appointment ===");
        specialty.bookAppointment();
        specialty.cancelAppointment();
        specialty.viewDoctorDetails();
    }
}
