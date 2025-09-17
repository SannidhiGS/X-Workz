// File: ClassroomRunner.java
package com.xworkz.classroom;

import com.xworkz.classroom.impl.ZoomClassImpl;

public class ClassroomRunner {
    public static void main(String[] args) {
        VirtualClassroom classroom = new ZoomClassImpl();
        classroom.joinClass();
        classroom.shareScreen();
        classroom.leaveClass();
    }
}
