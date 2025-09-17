package com.xworkz.navigation.impl;

import com.xworkz.navigation.NavigationService;

public class GoogleMapsNavImpl implements NavigationService {

    @Override
    public void startNavigation() {
        System.out.println("Starting navigation on Google Maps...");
    }

    @Override
    public void reRoute() {
        System.out.println("Re-routing on Google Maps...");
    }

    @Override
    public void endNavigation() {
        System.out.println("Ending navigation on Google Maps...");
    }
}
