package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class TrainRunner {
    public static void main(String[] args) {

        Train train1 = new Train(1, "Shatabdi Express", "Bangalore - Chennai");
        Train train2 = new Train(2, "Rajdhani Express", "Bangalore - Delhi");
        Train train3 = new Train(3, "Duronto Express", "Bangalore - Kolkata");
        Train train4 = new Train(4, "Humsafar Express", "Bangalore - Mumbai");
        Train train5 = new Train(5, "Garib Rath", "Bangalore - Hyderabad");
        Train train6 = new Train(6, "Mysore Express", "Bangalore - Mysore");
        Train train7 = new Train(7, "Karnataka Express", "Bangalore - Delhi");
        Train train8 = new Train(8, "Yesvantpur Express", "Bangalore - Pune");
        Train train9 = new Train(9, "Jan Shatabdi", "Bangalore - Hubli");
        Train train10 = new Train(10, "Intercity Express", "Bangalore - Tumkur");
        Train train11 = new Train(11, "Rajya Rani Express", "Bangalore - Mysore");
        Train train12 = new Train(12, "Udyan Express", "Bangalore - Mumbai");
        Train train13 = new Train(13, "Chalukya Express", "Bangalore - Hyderabad");
        Train train14 = new Train(14, "Brindavan Express", "Bangalore - Chennai");
        Train train15 = new Train(15, "Netravati Express", "Bangalore - Mangalore");
        Train train16 = new Train(16, "Yeshvantpur Express", "Bangalore - Ahmedabad");
        Train train17 = new Train(17, "Kaveri Express", "Bangalore - Trichy");
        Train train18 = new Train(18, "Sampangi Express", "Bangalore - Mysore");
        Train train19 = new Train(19, "Tirupati Express", "Bangalore - Tirupati");
        Train train20 = new Train(20, "Rameswaram Express", "Bangalore - Rameswaram");

        List<Train> trains = new ArrayList<>();
        trains.add(train1);
        trains.add(train2);
        trains.add(train3);
        trains.add(train4);
        trains.add(train5);
        trains.add(train6);
        trains.add(train7);
        trains.add(train8);
        trains.add(train9);
        trains.add(train10);
        trains.add(train11);
        trains.add(train12);
        trains.add(train13);
        trains.add(train14);
        trains.add(train15);
        trains.add(train16);
        trains.add(train17);
        trains.add(train18);
        trains.add(train19);
        trains.add(train20);

        for (Train train : trains) {
            System.out.println(train);
        }
    }
}
