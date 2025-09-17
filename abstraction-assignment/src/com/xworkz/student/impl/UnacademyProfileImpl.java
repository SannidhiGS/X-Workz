package com.xworkz.student.impl;

import com.xworkz.student.StudentProfile;

public class UnacademyProfileImpl implements StudentProfile {

    @Override
    public void updateProfile() {
        System.out.println("Updating profile in Unacademy...");
    }

    @Override
    public void viewScores() {
        System.out.println("Viewing scores in Unacademy...");
    }

    @Override
    public void changePassword() {
        System.out.println("Changing password in Unacademy...");
    }
}
