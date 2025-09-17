package com.xworkz.doctor;

import com.xworkz.doctor.impl.PractoDoctorImpl;

public class DoctorRunner {
    public static void main(String[] args) {
        DoctorAppointment appointment = new PractoDoctorImpl();
        appointment.bookAppointment();
        appointment.cancelAppointment();
        appointment.rateDoctor();
    }
}
