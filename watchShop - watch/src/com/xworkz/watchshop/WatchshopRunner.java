package com.xworkz.watchshop;



import com.xworkz.watchshop.watch.Watch;

class WatchShopRunner {
    public static void main(String[] args) {

        Watch watch1 = new Watch();
        watch1.setWatchName("Rolex");

        Watch watch2 = new Watch();
        watch2.setWatchName("Titan");

        Watch watch3 = new Watch();
        watch3.setWatchName("Fossil");

        Watch watch4 = new Watch();
        watch4.setWatchName("Casio");

        Watch watch5 = new Watch();
        watch5.setWatchName("Omega");

        Watch watch6 = new Watch();
        watch6.setWatchName("Timex");

        Watch watch7 = new Watch();
        watch7.setWatchName("Seiko");

        Watch watch8 = new Watch();
        watch8.setWatchName("Hublot");

        Watch watch9 = new Watch();
        watch9.setWatchName("Rado");

        WatchShop shop = new WatchShop();

        shop.addWatch(watch1);
        shop.addWatch(watch2);
        shop.addWatch(watch3);
        shop.addWatch(watch4);
        shop.addWatch(watch5);
        shop.addWatch(watch6);
        shop.addWatch(watch7);
        shop.addWatch(watch8);
        shop.addWatch(watch9);

        shop.getAllWatchDetails();
    }
}

