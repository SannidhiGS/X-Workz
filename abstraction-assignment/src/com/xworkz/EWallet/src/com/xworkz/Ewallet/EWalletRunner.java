package com.xworkz.Ewallet;

public class EWalletRunner {
    public static void main(String[] args) {
        EWallet e = new EWalletImpl();
        e.addMoney();
        e.payBill();
        e.viewTransactionHistory();
    }
}

