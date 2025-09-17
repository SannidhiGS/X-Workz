package com.xworkz.tutor.impl;

import com.xworkz.tutor.TutorBooking;

public class ByjusTutorImpl implements TutorBooking {

    @Override
    public void bookSession() {
        System.out.println("Booking a session with Byju's tutor...");
    }

    @Override
    public void rescheduleSession() {
        System.out.println("Rescheduling the session with Byju's tutor...");
    }

    @Override
    public void cancelSession() {
        System.out.println("Cancelling the session with Byju's tutor...");
    }
}
