package com.xworkz.tutor;

import com.xworkz.tutor.impl.ByjusTutorImpl;

public class TutorRunner {
    public static void main(String[] args) {
        TutorBooking tutor = new ByjusTutorImpl();
        tutor.bookSession();
        tutor.rescheduleSession();
        tutor.cancelSession();
    }
}
