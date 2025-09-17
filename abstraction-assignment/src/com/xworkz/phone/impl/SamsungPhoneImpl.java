// File: SamsungPhoneImpl.java
package com.xworkz.phone.impl;

import com.xworkz.phone.PhoneDialer;

public class SamsungPhoneImpl implements PhoneDialer {

    @Override
    public void makeCall() {
        System.out.println("Making a call from Samsung phone...");
    }

    @Override
    public void receiveCall() {
        System.out.println("Receiving a call on Samsung phone...");
    }

    @Override
    public void endCall() {
        System.out.println("Ending the call on Samsung phone...");
    }
}
