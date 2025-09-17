package com.xworkz.parent.impl;

import com.xworkz.parent.ParentCommunication;

public class EdmodoImpl implements ParentCommunication {

    @Override
    public void sendMessage() {
        System.out.println("Sending message via Edmodo...");
    }

    @Override
    public void viewGrades() {
        System.out.println("Viewing grades via Edmodo...");
    }

    @Override
    public void scheduleMeeting() {
        System.out.println("Scheduling meeting via Edmodo...");
    }
}
