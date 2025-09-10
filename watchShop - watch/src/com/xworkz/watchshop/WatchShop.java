package com.xworkz.watchshop;

import com.xworkz.watchshop.watch.Watch;



public class WatchShop {
    public WatchShop(int size){
        watches = new Watch[size];
    }

    public Watch[] watches;
    int index;

    public boolean addWatch(Watch watch){
        boolean isAdded = false;
        if(watch != null){
            watches[index++] = watch;
            isAdded = true;
        } else {
            System.out.println("Invalid watch data");
        }
        return isAdded;
    }

    public void getAllWatchDetails(){
        System.out.println("All watch details:");
        for(Watch watch : watches){
            if(watch != null){
                System.out.println("Watch ID: " + watch.getWatchId());
                System.out.println("Brand: " + watch.getBrand());
                System.out.println("Model: " + watch.getModel());
                System.out.println("Type: " + watch.getType());
                System.out.println("Price: " + watch.getPrice());
                System.out.println("Warranty: " + watch.getWarranty() + " years");
                System.out.println("---------------------------");
            }
        }
    }

    public String updateBrandById(int id, String newBrand){
        if(id != 0){
            for(Watch watch : watches){
                if(id == watch.getWatchId()){
                    watch.setBrand(newBrand);
                }
            }
        }
        return newBrand;
    }

    public String updateModelById(int id, String newModel){
        if(id != 0){
            for(Watch watch : watches){
                if(id == watch.getWatchId()){
                    watch.setModel(newModel);
                }
            }
        }
        return newModel;
    }

    public String updateTypeById(int id, String newType){
        if(id != 0){
            for(Watch watch : watches){
                if(id == watch.getWatchId()){
                    watch.setType(newType);
                }
            }
        }
        return newType;
    }

    public double updatePriceById(int id, double newPrice){
        if(id != 0){
            for(Watch watch : watches){
                if(id == watch.getWatchId()){
                    watch.setPrice(newPrice);
                }
            }
        }
        return newPrice;
    }

    public int updateWarrantyById(int id, int newWarranty){
        if(id != 0){
            for(Watch watch : watches){
                if(id == watch.getWatchId()){
                    watch.setWarranty(newWarranty);
                }
            }
        }
        return newWarranty;
    }

    public String getBrandById(int id){
        String brand = null;
        for(Watch watch : watches){
            if(id == watch.getWatchId()){
                brand = watch.getBrand();
            }
        }
        return brand;
    }

    public String getModelById(int id){
        String model = null;
        for(Watch watch : watches){
            if(id == watch.getWatchId()){
                model = watch.getModel();
            }
        }
        return model;
    }

    public String getTypeById(int id){
        String type = null;
        for(Watch watch : watches){
            if(id == watch.getWatchId()){
                type = watch.getType();
            }
        }
        return type;
    }

    public double getPriceById(int id){
        double price = 0;
        for(Watch watch : watches){
            if(id == watch.getWatchId()){
                price = watch.getPrice();
            }
        }
        return price;
    }

    public int getWarrantyById(int id){
        int warranty = 0;
        for(Watch watch : watches){
            if(id == watch.getWatchId()){
                warranty = watch.getWarranty();
            }
        }
        return warranty;
    }

    public boolean isWatchExistById(int id){
        for(Watch watch : watches){
            if(watch != null && watch.getWatchId() == id){
                return true;
            }
        }
        return false;
    }

    public int getTotalWatches(){
        return index;
    }
}
