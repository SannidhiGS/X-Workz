package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class HotelRunner {
    public static void main(String[] args) {

        Hotel hotel1 = new Hotel(1, "The Leela Palace");
        Hotel hotel2 = new Hotel(2, "Taj West End");
        Hotel hotel3 = new Hotel(3, "Shangri-La Hotel");
        Hotel hotel4 = new Hotel(4, "JW Marriott");
        Hotel hotel5 = new Hotel(5, "Radisson Blu");
        Hotel hotel6 = new Hotel(6, "ITC Windsor");
        Hotel hotel7 = new Hotel(7, "Hyatt Centric");
        Hotel hotel8 = new Hotel(8, "The Ritz-Carlton");
        Hotel hotel9 = new Hotel(9, "Sheraton Grand");
        Hotel hotel10 = new Hotel(10, "Holiday Inn");
        Hotel hotel11 = new Hotel(11, "ibis Bengaluru City Centre");
        Hotel hotel12 = new Hotel(12, "The Den");
        Hotel hotel13 = new Hotel(13, "Vivanta Bengaluru");
        Hotel hotel14 = new Hotel(14, "Clarks Exotica");
        Hotel hotel15 = new Hotel(15, "The Monarch Hotel");
        Hotel hotel16 = new Hotel(16, "Gokulam Grand");
        Hotel hotel17 = new Hotel(17, "Angsana Oasis");
        Hotel hotel18 = new Hotel(18, "The Paul Bangalore");
        Hotel hotel19 = new Hotel(19, "Hotel Royal Orchid");
        Hotel hotel20 = new Hotel(20, "Conrad Bangalore");

        List<Hotel> hotels = new ArrayList<>();
        hotels.add(hotel1);
        hotels.add(hotel2);
        hotels.add(hotel3);
        hotels.add(hotel4);
        hotels.add(hotel5);
        hotels.add(hotel6);
        hotels.add(hotel7);
        hotels.add(hotel8);
        hotels.add(hotel9);
        hotels.add(hotel10);
        hotels.add(hotel11);
        hotels.add(hotel12);
        hotels.add(hotel13);
        hotels.add(hotel14);
        hotels.add(hotel15);
        hotels.add(hotel16);
        hotels.add(hotel17);
        hotels.add(hotel18);
        hotels.add(hotel19);
        hotels.add(hotel20);

        for (Hotel hotel : hotels) {
            System.out.println(hotel);
        }
    }
}
