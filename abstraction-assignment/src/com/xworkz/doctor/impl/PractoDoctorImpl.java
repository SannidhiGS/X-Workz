package com.xworkz.doctor.impl;

import com.xworkz.doctor.DoctorAppointment;

public class PractoDoctorImpl implements DoctorAppointment {

    @Override
    public void bookAppointment() {
        System.out.println("Booking appointment via Practo...");
    }

    @Override
    public void cancelAppointment() {
        System.out.println("Cancelling appointment via Practo...");
    }

    @Override
    public void rateDoctor() {
        System.out.println("Rating the doctor via Practo...");
    }
}
