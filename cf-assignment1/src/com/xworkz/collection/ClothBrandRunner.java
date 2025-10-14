package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class ClothBrandRunner {
    public static void main(String[] args) {

        ClothBrand brand1 = new ClothBrand(1, "Zara");
        ClothBrand brand2 = new ClothBrand(2, "H&M");
        ClothBrand brand3 = new ClothBrand(3, "Levi's");
        ClothBrand brand4 = new ClothBrand(4, "Puma");
        ClothBrand brand5 = new ClothBrand(5, "Nike");
        ClothBrand brand6 = new ClothBrand(6, "Adidas");
        ClothBrand brand7 = new ClothBrand(7, "United Colors of Benetton");
        ClothBrand brand8 = new ClothBrand(8, "Tommy Hilfiger");
        ClothBrand brand9 = new ClothBrand(9, "Louis Philippe");
        ClothBrand brand10 = new ClothBrand(10, "Van Heusen");
        ClothBrand brand11 = new ClothBrand(11, "Flying Machine");
        ClothBrand brand12 = new ClothBrand(12, "Levis Signature");
        ClothBrand brand13 = new ClothBrand(13, "Superdry");
        ClothBrand brand14 = new ClothBrand(14, "Roadster");
        ClothBrand brand15 = new ClothBrand(15, "Allen Solly");
        ClothBrand brand16 = new ClothBrand(16, "Marks & Spencer");
        ClothBrand brand17 = new ClothBrand(17, "Jack & Jones");
        ClothBrand brand18 = new ClothBrand(18, "Pepe Jeans");
        ClothBrand brand19 = new ClothBrand(19, "Celio");
        ClothBrand brand20 = new ClothBrand(20, "Levi's Curve ID");

        List<ClothBrand> brands = new ArrayList<>();
        brands.add(brand1);
        brands.add(brand2);
        brands.add(brand3);
        brands.add(brand4);
        brands.add(brand5);
        brands.add(brand6);
        brands.add(brand7);
        brands.add(brand8);
        brands.add(brand9);
        brands.add(brand10);
        brands.add(brand11);
        brands.add(brand12);
        brands.add(brand13);
        brands.add(brand14);
        brands.add(brand15);
        brands.add(brand16);
        brands.add(brand17);
        brands.add(brand18);
        brands.add(brand19);
        brands.add(brand20);

        for (ClothBrand brand : brands) {
            System.out.println(brand);
        }
    }
}
