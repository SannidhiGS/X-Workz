package com.xworkz.navigation;

import com.xworkz.navigation.impl.GoogleMapsNavImpl;

public class NavigationRunner {
    public static void main(String[] args) {
        NavigationService nav = new GoogleMapsNavImpl();
        nav.startNavigation();
        nav.reRoute();
        nav.endNavigation();
    }
}
