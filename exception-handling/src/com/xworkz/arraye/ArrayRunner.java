package com.xworkz.arraye;

public class ArrayRunner {
    public static void main(String[] args) {
        System.out.println("The main started");

        try {
            int pincode[] = new int[3];
            pincode[0] = 577415;
            pincode[1] = 897880;
            pincode[2] = 567676;
            pincode[3] = 786656;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bound");
        }
    }
}
