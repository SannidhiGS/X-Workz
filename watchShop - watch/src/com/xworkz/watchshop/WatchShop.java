package com.xworkz.watchshop;

import com.xworkz.watchshop.watch.Watch;

public class WatchShop {
    Watch[] watches = new Watch[9];
    int index;

    public boolean addWatch(Watch watch) {
        boolean isValid = false;
        if (watch != null && index < watches.length) {
            watches[index++] = watch;
            isValid = true;
        } else {
            System.out.println("Watch is not valid or shop is full");
        }
        return isValid;
    }

    public void getAllWatchDetails() {
        for (Watch watch : watches) {
            if (watch != null) {
                System.out.println("Watch Name: " + watch.getWatchName());
            }
        }
    }
}
