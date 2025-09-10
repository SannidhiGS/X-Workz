package com.xworkz.watchshop;



import com.xworkz.watchshop.watch.Watch;
import com.xworkz.watchshop.WatchShop;

import java.util.Scanner;

public class WatchShopRunner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of watch details you want to enter");
        int size = sc.nextInt();

        WatchShop watchShop = new WatchShop(size);

        System.out.println("The available watch slots are " + watchShop.watches.length);

        for(int i = 0; i < size; i++){
            Watch watch = new Watch();

            System.out.println("Enter the watch ID");
            watch.setWatchId(sc.nextInt());

            System.out.println("Enter the watch brand");
            watch.setBrand(sc.next());

            System.out.println("Enter the watch model");
            watch.setModel(sc.next());

            System.out.println("Enter the watch type");
            watch.setType(sc.next());

            System.out.println("Enter the watch price");
            watch.setPrice(sc.nextDouble());

            System.out.println("Enter the warranty period (in years)");
            watch.setWarranty(sc.nextInt());

            watchShop.addWatch(watch);
        }

        watchShop.getAllWatchDetails();

        watchShop.updateBrandById(1, "Rolex");
        watchShop.updateModelById(1, "Submariner");
        watchShop.updateTypeById(1, "Analog");
        watchShop.updatePriceById(1, 15000.00);
        watchShop.updateWarrantyById(1, 5);

        watchShop.getAllWatchDetails();

        System.out.println("Enter the id to fetch the brand:");
        String brand = watchShop.getBrandById(sc.nextInt());
        System.out.println(brand);

        System.out.println("Enter the id to fetch the model:");
        String model = watchShop.getModelById(sc.nextInt());
        System.out.println(model);

        System.out.println("Enter the id to fetch the type:");
        String type = watchShop.getTypeById(sc.nextInt());
        System.out.println(type);

        System.out.println("Enter the id to fetch the price:");
        double price = watchShop.getPriceById(sc.nextInt());
        System.out.println(price);

        System.out.println("Enter the id to fetch the warranty:");
        int warranty = watchShop.getWarrantyById(sc.nextInt());
        System.out.println(warranty);

        System.out.println("Is watch with ID 1 exists:");
        boolean exists = watchShop.isWatchExistById(1);
        System.out.println(exists);

        System.out.println("Total watches added:");
        int total = watchShop.getTotalWatches();
        System.out.println(total);
    }
}

//class WatchShopRunner {
//    public static void main(String[] args) {
//
//        Watch watch1 = new Watch();
//        watch1.setWatchName("Rolex");
//
//        Watch watch2 = new Watch();
//        watch2.setWatchName("Titan");
//
//        Watch watch3 = new Watch();
//        watch3.setWatchName("Fossil");
//
//        Watch watch4 = new Watch();
//        watch4.setWatchName("Casio");
//
//        Watch watch5 = new Watch();
//        watch5.setWatchName("Omega");
//
//        Watch watch6 = new Watch();
//        watch6.setWatchName("Timex");
//
//        Watch watch7 = new Watch();
//        watch7.setWatchName("Seiko");
//
//        Watch watch8 = new Watch();
//        watch8.setWatchName("Hublot");
//
//        Watch watch9 = new Watch();
//        watch9.setWatchName("Rado");
//
//        WatchShop shop = new WatchShop();
//
//        shop.addWatch(watch1);
//        shop.addWatch(watch2);
//        shop.addWatch(watch3);
//        shop.addWatch(watch4);
//        shop.addWatch(watch5);
//        shop.addWatch(watch6);
//        shop.addWatch(watch7);
//        shop.addWatch(watch8);
//        shop.addWatch(watch9);
//
//        shop.getAllWatchDetails();
//    }
//}
//
