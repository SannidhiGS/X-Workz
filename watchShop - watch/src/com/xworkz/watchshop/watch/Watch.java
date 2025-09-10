package com.xworkz.watchshop.watch;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Watch {
    private int watchId;
    private String brand;
    private String model;
    private String type;
    private double price;
    private int warranty;
}

