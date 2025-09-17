package com.xworkz.timetable;

import com.xworkz.timetable.impl.SchoolTimeTableImpl;

public class TimeTableRunner {
    public static void main(String[] args) {
        TimeTableManager manager = new SchoolTimeTableImpl();
        manager.addClass();
        manager.rescheduleClass();
        manager.deleteClass();
    }
}
