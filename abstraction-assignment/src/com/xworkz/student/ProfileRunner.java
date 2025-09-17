package com.xworkz.student;

import com.xworkz.student.impl.UnacademyProfileImpl;

public class ProfileRunner {
    public static void main(String[] args) {
        StudentProfile profile = new UnacademyProfileImpl();
        profile.updateProfile();
        profile.viewScores();
        profile.changePassword();
    }
}
