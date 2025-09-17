package com.xworkz.hotel.impl;

import com.xworkz.hotel.HotelBooking;

public class OyoRoomsImpl implements HotelBooking {

    @Override
    public void searchHotel() {
        System.out.println("Searching hotels on OYO Rooms...");
    }

    @Override
    public void bookRoom() {
        System.out.println("Booking room on OYO Rooms...");
    }

    @Override
    public void cancelRoom() {
        System.out.println("Cancelling room on OYO Rooms...");
    }
}
