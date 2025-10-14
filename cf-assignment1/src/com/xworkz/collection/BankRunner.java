package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class BankRunner {
    public static void main(String[] args) {

        Bank bank1 = new Bank(1, "State Bank of India", "MG Road", "SBIN000001");
        Bank bank2 = new Bank(2, "HDFC Bank", "Indiranagar", "HDFC000002");
        Bank bank3 = new Bank(3, "ICICI Bank", "Koramangala", "ICIC000003");
        Bank bank4 = new Bank(4, "Axis Bank", "Brigade Road", "UTIB000004");
        Bank bank5 = new Bank(5, "Punjab National Bank", "Jayanagar", "PUNB000005");
        Bank bank6 = new Bank(6, "Canara Bank", "Whitefield", "CNRB000006");
        Bank bank7 = new Bank(7, "Kotak Mahindra Bank", "Bannerghatta Road", "KKBK000007");
        Bank bank8 = new Bank(8, "Bank of Baroda", "Malleshwaram", "BARB000008");
        Bank bank9 = new Bank(9, "IDBI Bank", "HSR Layout", "IBKL000009");
        Bank bank10 = new Bank(10, "IndusInd Bank", "Marathahalli", "INDB000010");
        Bank bank11 = new Bank(11, "Yes Bank", "Richmond Road", "YESB000011");
        Bank bank12 = new Bank(12, "Union Bank", "Basavanagudi", "UBIN000012");
        Bank bank13 = new Bank(13, "Federal Bank", "Rajajinagar", "FDRL000013");
        Bank bank14 = new Bank(14, "IDFC First Bank", "Whitefield", "IDFB000014");
        Bank bank15 = new Bank(15, "South Indian Bank", "Jayanagar", "SIBL000015");
        Bank bank16 = new Bank(16, "Karur Vysya Bank", "MG Road", "KVBL000016");
        Bank bank17 = new Bank(17, "City Union Bank", "Koramangala", "CIUB000017");
        Bank bank18 = new Bank(18, "RBL Bank", "Brigade Road", "RBIN000018");
        Bank bank19 = new Bank(19, "Yes Bank", "Indiranagar", "YESB000019");
        Bank bank20 = new Bank(20, "AU Small Finance Bank", "Marathahalli", "AUBL000020");

        List<Bank> banks = new ArrayList<>();
        banks.add(bank1);
        banks.add(bank2);
        banks.add(bank3);
        banks.add(bank4);
        banks.add(bank5);
        banks.add(bank6);
        banks.add(bank7);
        banks.add(bank8);
        banks.add(bank9);
        banks.add(bank10);
        banks.add(bank11);
        banks.add(bank12);
        banks.add(bank13);
        banks.add(bank14);
        banks.add(bank15);
        banks.add(bank16);
        banks.add(bank17);
        banks.add(bank18);
        banks.add(bank19);
        banks.add(bank20);

        for (Bank bank : banks) {
            System.out.println(bank);
        }
    }
}
