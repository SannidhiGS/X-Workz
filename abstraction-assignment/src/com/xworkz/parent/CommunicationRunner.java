package com.xworkz.parent;

import com.xworkz.parent.impl.EdmodoImpl;

public class CommunicationRunner {
    public static void main(String[] args) {
        ParentCommunication communication = new EdmodoImpl();
        communication.sendMessage();
        communication.viewGrades();
        communication.scheduleMeeting();
    }
}
