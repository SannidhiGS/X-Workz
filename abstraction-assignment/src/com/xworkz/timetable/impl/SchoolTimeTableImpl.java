package com.xworkz.timetable.impl;

import com.xworkz.timetable.TimeTableManager;

public class SchoolTimeTableImpl implements TimeTableManager {

    @Override
    public void addClass() {
        System.out.println("Adding a class to the school timetable...");
    }

    @Override
    public void rescheduleClass() {
        System.out.println("Rescheduling a class in the school timetable...");
    }

    @Override
    public void deleteClass() {
        System.out.println("Deleting a class from the school timetable...");
    }
}
