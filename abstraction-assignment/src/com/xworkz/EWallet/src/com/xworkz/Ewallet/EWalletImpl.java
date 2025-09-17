package com.xworkz.Ewallet;

public class EWalletImpl implements EWallet {
    @Override
    public void addMoney() { System.out.println("Adding money"); }
    @Override
    public void payBill() { System.out.println("Paying bill"); }
    @Override
    public void viewTransactionHistory() { System.out.println("Viewing transaction history"); }
}

