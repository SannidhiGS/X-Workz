package com.xworkz.generics;

import java.util.ArrayList;
import java.util.List;

public class InformationRunner {
    public static void main(String[] args) {

        List<Integer> idnum=new ArrayList<>();
        idnum.add(1);
        idnum.add(2);
        idnum.add(3);
        idnum.add(4);
        idnum.add(5);
        idnum.add(6);
        idnum.add(7);
        idnum.add(8);
        idnum.add(9);
        idnum.add(10);
        idnum.add(11);
        idnum.add(12);
        idnum.add(13);
        idnum.add(14);
        idnum.add(15);
        System.out.println("The ids are:");
        for (Integer idNos:idnum){
            System.out.println(idNos);
        }
        System.out.println("The size of the list is "+idnum.size());


        List<String> contactName=new ArrayList<>();
        contactName.add("Amma");
        contactName.add("Abhi");
        contactName.add("AnuChikkamma");
        contactName.add("Baluanna");
        contactName.add("Bharath");
        contactName.add("Dodamma");
        contactName.add("Divya Akka");
        contactName.add("Harshi");
        contactName.add("Himmu");
        contactName.add("Pappa");
        contactName.add("Tamani");
        contactName.add("Prathvik");
        contactName.add("Vedhanth");
        contactName.add("Vaishu");
        contactName.add("Vishwanath mama");
        System.out.println("The contact names are: ");
        for (Object contactNames:contactName){
            System.out.println(contactNames);
        }
        System.out.println("No of contactName are:"+contactName.size());



        List<Long> contactNo=new ArrayList<>();
        contactNo.add(9481174030L);
        contactNo.add(9878675645L);
        contactNo.add(8967894576L);
        contactNo.add(6686458825L);
        contactNo.add(8956459800L);
        contactNo.add(8277210234L);
        contactNo.add(8897575757L);
        contactNo.add(7878758900L);
        contactNo.add(6745907868L);
        contactNo.add(9420867646L);
        contactNo.add(9480473913L);
        contactNo.add(6364267689L);
        contactNo.add(8746596879L);
        contactNo.add(6769087987L);
        contactNo.add(7769879690L);
        System.out.println("The contact names are: ");
        for (Object contactNos:contactNo){
            System.out.println(contactNos);
        }
        System.out.println("No of contactName are:"+contactNo.size());


        List<Double> phonePay=new ArrayList<>();
        phonePay.add(10000.60D);
        phonePay.add(50000D);
        phonePay.add(1000D);
        phonePay.add(8900.50D);
        phonePay.add(8956D);
        phonePay.add(82772D);
        phonePay.add(88975D);
        phonePay.add(7878D);
        phonePay.add(67459D);
        phonePay.add(94208D);
        phonePay.add(94804D);
        phonePay.add(6364D);
        phonePay.add(100D);
        phonePay.add(6700.78D);
        phonePay.add(776.00D);
        System.out.println("The recent phone pay trasaction are: ");
        for (Object phonePayDet:phonePay){
            System.out.println(phonePayDet);
        }
        System.out.println("No of recent trasactions are:"+phonePay.size());


        List<Boolean> isMoneyReturned=new ArrayList<>();
        isMoneyReturned.add(true);
        isMoneyReturned.add(false);
        isMoneyReturned.add(true);
        isMoneyReturned.add(true);
        isMoneyReturned.add(true);
        isMoneyReturned.add(true);
        isMoneyReturned.add(true);
        isMoneyReturned.add(true);
        isMoneyReturned.add(true);
        isMoneyReturned.add(false);
        isMoneyReturned.add(true);
        isMoneyReturned.add(false);
        isMoneyReturned.add(true);
        isMoneyReturned.add(false);
        isMoneyReturned.add(true);
        System.out.println("The recent phone pay trasaction are: ");
        for (Object isMoneyReturnedData:isMoneyReturned){
            System.out.println(isMoneyReturnedData);
        }
        System.out.println("No of recent isMoneyReturnedData are:"+isMoneyReturned.size());

        List<Character> firstLetter=new ArrayList<>();
        firstLetter.add('A');
        firstLetter.add('A');
        firstLetter.add('A');
        firstLetter.add('B');
        firstLetter.add('B');
        firstLetter.add('D');
        firstLetter.add('D');
        firstLetter.add('H');
        firstLetter.add('H');
        firstLetter.add('P');
        firstLetter.add('T');
        firstLetter.add('P');
        firstLetter.add('V');
        firstLetter.add('V');
        firstLetter.add('V');
        System.out.println("The first letter of contact names are: ");
        for (Object firstLetterStart:firstLetter){
            System.out.println(firstLetterStart);
        }
        System.out.println("size:"+firstLetter.size());


        List<Float> rating=new ArrayList<>();
        rating.add(5.0F);
        rating.add(3.5F);
        rating.add(4.0F);
        rating.add(2F);
        rating.add(5.0F);
        rating.add(4.3F);
        rating.add(4.6F);
        rating.add(5.0f);
        rating.add(4F);
        rating.add(3F);
        rating.add(4F);
        rating.add(5F);
        rating.add(4F);
        rating.add(3F);
        rating.add(4.7F);
        System.out.println("Rating based on frequently contacted: ");
        for (Object ratings:rating){
            System.out.println(ratings);
        }
        System.out.println("size:"+rating.size());
    }
}
