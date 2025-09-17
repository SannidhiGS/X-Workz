// File: SchoolAppImpl.java
package com.xworkz.school.impl;

import com.xworkz.school.SchoolAttendance;

public class SchoolAppImpl implements SchoolAttendance {

    @Override
    public void markAttendance() {
        System.out.println("Marking student attendance in School App...");
    }

    @Override
    public void viewReport() {
        System.out.println("Viewing attendance report in School App...");
    }

    @Override
    public void applyLeave() {
        System.out.println("Applying for leave through School App...");
    }
}
