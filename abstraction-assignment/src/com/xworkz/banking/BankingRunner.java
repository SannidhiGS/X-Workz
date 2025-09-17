// File: BankingRunner.java
package com.xworkz.banking;

import com.xworkz.banking.impl.SBIAppImpl;

public class BankingRunner {
    public static void main(String[] args) {
        BankingApp app = new SBIAppImpl();
        app.checkBalance();
        app.payBill();
        app.sendMoney();
    }
}
