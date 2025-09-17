// File: PhoneRunner.java
package com.xworkz.phone;

import com.xworkz.phone.impl.SamsungPhoneImpl;

public class PhoneRunner {
    public static void main(String[] args) {
        PhoneDialer dialer = new SamsungPhoneImpl();
        dialer.makeCall();
        dialer.receiveCall();
        dialer.endCall();
    }
}
