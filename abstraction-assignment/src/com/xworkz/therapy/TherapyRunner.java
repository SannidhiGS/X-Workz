package com.xworkz.therapy;

import com.xworkz.therapy.impl.BetterHelpImpl;

public class TherapyRunner {
    public static void main(String[] args) {
        TherapyBooking booking = new BetterHelpImpl();
        booking.scheduleSession();
        booking.messageTherapist();
        booking.endSession();
    }
}
