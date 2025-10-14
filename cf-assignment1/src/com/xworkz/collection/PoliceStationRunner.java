package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class PoliceStationRunner {
    public static void main(String[] args) {

        PoliceStation ps1 = new PoliceStation(1, "Central Police Station", "MG Road");
        PoliceStation ps2 = new PoliceStation(2, "Koramangala Police Station", "Koramangala");
        PoliceStation ps3 = new PoliceStation(3, "Jayanagar Police Station", "Jayanagar");
        PoliceStation ps4 = new PoliceStation(4, "Brigade Road Police Station", "Brigade Road");
        PoliceStation ps5 = new PoliceStation(5, "Whitefield Police Station", "Whitefield");
        PoliceStation ps6 = new PoliceStation(6, "HSR Layout Police Station", "HSR Layout");
        PoliceStation ps7 = new PoliceStation(7, "Indiranagar Police Station", "Indiranagar");
        PoliceStation ps8 = new PoliceStation(8, "Malleshwaram Police Station", "Malleshwaram");
        PoliceStation ps9 = new PoliceStation(9, "Marathahalli Police Station", "Marathahalli");
        PoliceStation ps10 = new PoliceStation(10, "Basavanagudi Police Station", "Basavanagudi");
        PoliceStation ps11 = new PoliceStation(11, "Rajajinagar Police Station", "Rajajinagar");
        PoliceStation ps12 = new PoliceStation(12, "Kengeri Police Station", "Kengeri");
        PoliceStation ps13 = new PoliceStation(13, "Banashankari Police Station", "Banashankari");
        PoliceStation ps14 = new PoliceStation(14, "Electronic City Police Station", "Electronic City");
        PoliceStation ps15 = new PoliceStation(15, "Yelahanka Police Station", "Yelahanka");
        PoliceStation ps16 = new PoliceStation(16, "Peenya Police Station", "Peenya");
        PoliceStation ps17 = new PoliceStation(17, "Vijayanagar Police Station", "Vijayanagar");
        PoliceStation ps18 = new PoliceStation(18, "Hebbal Police Station", "Hebbal");
        PoliceStation ps19 = new PoliceStation(19, "Sanjay Nagar Police Station", "Sanjay Nagar");
        PoliceStation ps20 = new PoliceStation(20, "Kumaraswamy Layout Police Station", "Kumaraswamy Layout");

        List<PoliceStation> stations = new ArrayList<>();
        stations.add(ps1);
        stations.add(ps2);
        stations.add(ps3);
        stations.add(ps4);
        stations.add(ps5);
        stations.add(ps6);
        stations.add(ps7);
        stations.add(ps8);
        stations.add(ps9);
        stations.add(ps10);
        stations.add(ps11);
        stations.add(ps12);
        stations.add(ps13);
        stations.add(ps14);
        stations.add(ps15);
        stations.add(ps16);
        stations.add(ps17);
        stations.add(ps18);
        stations.add(ps19);
        stations.add(ps20);

        for (PoliceStation ps : stations) {
            System.out.println(ps);
        }
    }
}
