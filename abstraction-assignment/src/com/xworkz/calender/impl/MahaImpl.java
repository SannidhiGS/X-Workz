package com.xworkz.calender.impl;

import com.xworkz.calender.CalenderService;

public class MahaImpl implements CalenderService {
    @Override
    public void addEvent() {
        System.out.println("Add the Event");
    }

    @Override
    public void deleteEvent() {
        System.out.println("Delete the Event");
    }

    @Override
    public void remindEvent() {
        System.out.println("Delete the Event");
    }
}
