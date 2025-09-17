// File: SchoolRunner.java
package com.xworkz.school;

import com.xworkz.school.impl.SchoolAppImpl;

public class SchoolRunner {
    public static void main(String[] args) {
        SchoolAttendance attendance = new SchoolAppImpl();
        attendance.markAttendance();
        attendance.viewReport();
        attendance.applyLeave();
    }
}
