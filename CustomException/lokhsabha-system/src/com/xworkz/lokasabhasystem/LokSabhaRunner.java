package com.xworkz.lokasabhasystem;

import com.xworkz.lokasabhasystem.lokasabha.LokSabha;
import com.xworkz.lokasabhasystem.politician.Politician;

import java.util.Scanner;

public class LokSabhaRunner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Politician politician = new Politician();
        LokSabha lokSabha = new LokSabha();
        lokSabha.setPolitician(politician);

        String input;
        do {
            System.out.println("\n=== LokSabha System Menu ===");
            System.out.println("Enter 1 for set politician id");
            System.out.println("Enter 2 for set politician name");
            System.out.println("Enter 3 for set party name");
            System.out.println("Enter 4 for set constituency");
            System.out.println("Enter 5 for set age");
            System.out.println("Enter 6 for set state");
            System.out.println("Enter 7 for view politician data");
            System.out.println("Enter 8 for exit");
            System.out.print("Enter your choice: ");

            input = sc.nextLine();

            switch (input) {
                case "1":
                    System.out.print("Enter Politician Id: ");
                    politician.setPoliticianId(sc.nextInt());
                    sc.nextLine();
                    break;

                case "2":
                    System.out.print("Enter Politician Name: ");
                    politician.setPoliticianName(sc.nextLine());
                    break;

                case "3":
                    System.out.print("Enter Party Name: ");
                    politician.setPartyName(sc.nextLine());
                    break;

                case "4":
                    System.out.print("Enter Constituency: ");
                    politician.setConstituency(sc.nextLine());
                    break;

                case "5":
                    System.out.print("Enter Age: ");
                    politician.setAge(sc.nextInt());
                    sc.nextLine();
                    break;

                case "6":
                    System.out.print("Enter State: ");
                    politician.setState(sc.nextLine());
                    break;

                case "7":
                    System.out.println("\n--- Politician Details ---");
                    System.out.println("Id          : " + politician.getPoliticianId());
                    System.out.println("Name        : " + politician.getPoliticianName());
                    System.out.println("Party       : " + politician.getPartyName());
                    System.out.println("Constituency: " + politician.getConstituency());
                    System.out.println("Age         : " + politician.getAge());
                    System.out.println("State       : " + politician.getState());
                    break;

                case "8":
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }

        } while (!input.equals("8"));

    }
}
