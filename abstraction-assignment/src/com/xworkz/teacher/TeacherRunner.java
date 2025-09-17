package com.xworkz.teacher;

import com.xworkz.teacher.impl.VedantuTeacherImpl;

public class TeacherRunner {
    public static void main(String[] args) {
        TeacherDashboard dashboard = new VedantuTeacherImpl();
        dashboard.addLecture();
        dashboard.assignHomework();
        dashboard.gradeAssignment();
    }
}
