// File: ZoomClassImpl.java
package com.xworkz.classroom.impl;

import com.xworkz.classroom.VirtualClassroom;

public class ZoomClassImpl implements VirtualClassroom {

    @Override
    public void joinClass() {
        System.out.println("Joining Zoom virtual class...");
    }

    @Override
    public void shareScreen() {
        System.out.println("Sharing screen in Zoom class...");
    }

    @Override
    public void leaveClass() {
        System.out.println("Leaving Zoom virtual class...");
    }
}
