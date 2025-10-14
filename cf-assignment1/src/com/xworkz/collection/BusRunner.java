package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class BusRunner {
    public static void main(String[] args) {

        Bus bus1 = new Bus(1, "KIAS", "MG Road - Whitefield");
        Bus bus2 = new Bus(2, "VRL", "Majestic - Airport");
        Bus bus3 = new Bus(3, "KSRTC", "Bangalore - Mysore");
        Bus bus4 = new Bus(4, "BMTC", "Indiranagar - Koramangala");
        Bus bus5 = new Bus(5, "Neeta", "MG Road - Electronic City");
        Bus bus6 = new Bus(6, "SRS", "Bangalore - Chennai");
        Bus bus7 = new Bus(7, "Shivamogga Travels", "Bangalore - Shivamogga");
        Bus bus8 = new Bus(8, "Parveen Travels", "Majestic - Hosur");
        Bus bus9 = new Bus(9, "Orange Travels", "Whitefield - Kolar");
        Bus bus10 = new Bus(10, "VRL Classic", "MG Road - Tumkur");
        Bus bus11 = new Bus(11, "KSRTC Volvo", "Bangalore - Hubli");
        Bus bus12 = new Bus(12, "BMTC Airavat", "Majestic - Yelahanka");
        Bus bus13 = new Bus(13, "SRS Deluxe", "Bangalore - Salem");
        Bus bus14 = new Bus(14, "Orange Express", "MG Road - Hosur");
        Bus bus15 = new Bus(15, "Neeta Express", "Whitefield - Kolar");
        Bus bus16 = new Bus(16, "VRL Super", "Bangalore - Mangalore");
        Bus bus17 = new Bus(17, "KSRTC Rajahamsa", "Bangalore - Coorg");
        Bus bus18 = new Bus(18, "Shivamogga Volvo", "Majestic - Shivamogga");
        Bus bus19 = new Bus(19, "Parveen Deluxe", "Whitefield - Hosur");
        Bus bus20 = new Bus(20, "BMTC City", "MG Road - Koramangala");

        List<Bus> buses = new ArrayList<>();
        buses.add(bus1);
        buses.add(bus2);
        buses.add(bus3);
        buses.add(bus4);
        buses.add(bus5);
        buses.add(bus6);
        buses.add(bus7);
        buses.add(bus8);
        buses.add(bus9);
        buses.add(bus10);
        buses.add(bus11);
        buses.add(bus12);
        buses.add(bus13);
        buses.add(bus14);
        buses.add(bus15);
        buses.add(bus16);
        buses.add(bus17);
        buses.add(bus18);
        buses.add(bus19);
        buses.add(bus20);

        for (Bus bus : buses) {
            System.out.println(bus);
        }
    }
}
