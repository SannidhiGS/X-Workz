package com.xworkz.pill;

import com.xworkz.pill.impl.MGReminderImpl;

public class PillRunner {
    public static void main(String[] args) {
        PillReminder reminder = new MGReminderImpl();
        reminder.addMedicine();
        reminder.setTime();
        reminder.snoozeReminder();
    }
}
