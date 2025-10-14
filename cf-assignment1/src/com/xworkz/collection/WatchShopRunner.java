package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class WatchShopRunner {
    public static void main(String[] args) {

        WatchShop watch1 = new WatchShop(1, "Fastrack");
        WatchShop watch2 = new WatchShop(2, "Titan");
        WatchShop watch3 = new WatchShop(3, "Sonata");
        WatchShop watch4 = new WatchShop(4, "Rolex");
        WatchShop watch5 = new WatchShop(5, "Casio");
        WatchShop watch6 = new WatchShop(6, "Timex");
        WatchShop watch7 = new WatchShop(7, "Hublot");
        WatchShop watch8 = new WatchShop(8, "Omega");
        WatchShop watch9 = new WatchShop(9, "Tissot");
        WatchShop watch10 = new WatchShop(10, "Seiko");
        WatchShop watch11 = new WatchShop(11, "Citizen");
        WatchShop watch12 = new WatchShop(12, "Rado");
        WatchShop watch13 = new WatchShop(13, "Tag Heuer");
        WatchShop watch14 = new WatchShop(14, "Longines");
        WatchShop watch15 = new WatchShop(15, "Emporio Armani");
        WatchShop watch16 = new WatchShop(16, "Diesel");
        WatchShop watch17 = new WatchShop(17, "Michael Kors");
        WatchShop watch18 = new WatchShop(18, "Versace");
        WatchShop watch19 = new WatchShop(19, "Movado");
        WatchShop watch20 = new WatchShop(20, "Daniel Wellington");

        List<WatchShop> watches = new ArrayList<>();
        watches.add(watch1);
        watches.add(watch2);
        watches.add(watch3);
        watches.add(watch4);
        watches.add(watch5);
        watches.add(watch6);
        watches.add(watch7);
        watches.add(watch8);
        watches.add(watch9);
        watches.add(watch10);
        watches.add(watch11);
        watches.add(watch12);
        watches.add(watch13);
        watches.add(watch14);
        watches.add(watch15);
        watches.add(watch16);
        watches.add(watch17);
        watches.add(watch18);
        watches.add(watch19);
        watches.add(watch20);

        // Printing all watch details
        for (WatchShop watch : watches) {
            System.out.println(watch);
        }
    }
}
