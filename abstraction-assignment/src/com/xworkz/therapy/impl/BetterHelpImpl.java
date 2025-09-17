package com.xworkz.therapy.impl;

import com.xworkz.therapy.TherapyBooking;

public class BetterHelpImpl implements TherapyBooking {

    @Override
    public void scheduleSession() {
        System.out.println("Scheduling therapy session in BetterHelp...");
    }

    @Override
    public void messageTherapist() {
        System.out.println("Messaging therapist in BetterHelp...");
    }

    @Override
    public void endSession() {
        System.out.println("Ending therapy session in BetterHelp...");
    }
}
