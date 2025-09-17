// File: SBIAppImpl.java
package com.xworkz.banking.impl;

import com.xworkz.banking.BankingApp;

public class SBIAppImpl implements BankingApp {

    @Override
    public void checkBalance() {
        System.out.println("Checking account balance in SBI App...");
    }

    @Override
    public void payBill() {
        System.out.println("Paying bill using SBI App...");
    }

    @Override
    public void sendMoney() {
        System.out.println("Sending money through SBI App...");
    }
}
