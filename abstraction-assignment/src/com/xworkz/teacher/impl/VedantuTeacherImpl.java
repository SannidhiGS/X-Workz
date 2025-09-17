package com.xworkz.teacher.impl;

import com.xworkz.teacher.TeacherDashboard;

public class VedantuTeacherImpl implements TeacherDashboard {

    @Override
    public void addLecture() {
        System.out.println("Adding lecture in Vedantu teacher dashboard...");
    }

    @Override
    public void assignHomework() {
        System.out.println("Assigning homework in Vedantu teacher dashboard...");
    }

    @Override
    public void gradeAssignment() {
        System.out.println("Grading assignments in Vedantu teacher dashboard...");
    }
}
