package com.xworkz.hotel;

import com.xworkz.hotel.impl.OyoRoomsImpl;

public class HotelRunner {
    public static void main(String[] args) {
        HotelBooking hotel = new OyoRoomsImpl();
        hotel.searchHotel();
        hotel.bookRoom();
        hotel.cancelRoom();
    }
}
