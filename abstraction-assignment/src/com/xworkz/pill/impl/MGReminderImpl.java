package com.xworkz.pill.impl;

import com.xworkz.pill.PillReminder;

public class MGReminderImpl implements PillReminder {

    @Override
    public void addMedicine() {
        System.out.println("Adding medicine in 1MG Reminder...");
    }

    @Override
    public void setTime() {
        System.out.println("Setting time for medicine in 1MG Reminder...");
    }

    @Override
    public void snoozeReminder() {
        System.out.println("Snoozing reminder in 1MG Reminder...");
    }
}
