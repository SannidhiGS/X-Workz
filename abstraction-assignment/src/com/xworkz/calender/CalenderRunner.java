package com.xworkz.calender;

import com.xworkz.calender.impl.MahaImpl;

public class CalenderRunner {
    public static void main(String[] args) {
        CalenderService service=new MahaImpl();
        service.addEvent();
        service.deleteEvent();
        service.remindEvent();
    }
}
