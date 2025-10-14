package com.xworkz.collection;

import java.util.*;

public class NartionalParkRunner {


    public static void main(String[] args) {

        Collection collection=new ArrayList();

        collection.add("Kaziranga National Park");
        collection.add("Jim Corbett National Park");
        collection.add("Gir National Park");
        collection.add("Sundarbans National Park");
        collection.add("Bandhavgarh National Park");
        collection.add("Ranthambore National Park");
        collection.add("Periyar National Park");
        collection.add("Kanha National Park");
        collection.add("Mudumalai National Park");
        collection.add("Nanda Devi National Park");
        collection.add("Valley of Flowers National Park");
        collection.add("Manas National Park");
        collection.add("Hemis National Park");
        collection.add("Keoladeo National Park");
        collection.add("Silent Valley National Park");
        collection.add("Great Himalayan National Park");
        collection.add("Desert National Park");
        collection.add("Bannerghatta National Park");
        collection.add("Eravikulam National Park");
        collection.add("Pench National Park");
        collection.add("Tadoba Andhari National Park");
        collection.add("Dudhwa National Park");
        collection.add("Indravati National Park");
        collection.add("Sanjay Gandhi National Park");
        collection.add("Simlipal National Park");
        collection.add("Anshi National Park");
        collection.add("Balpakram National Park");
        collection.add("Buxa National Park");
        collection.add("Neora Valley National Park");
        collection.add("Rajaji National Park");

        Collection forum=new ArrayList();
        forum.add("LifeStyle");
        forum.add("H&M");
        forum.add("Nyka");
        forum.add("EazyBuy");
        forum.add("puma");
        forum.add("Acer");
        forum.add("Adidas");
        forum.add("lenskart");
        forum.add("BurgerKing");
        forum.add("Dominos");
        forum.add("MacDonald");
        forum.add("KFC");
        forum.add("Levis");
        forum.add("Libass");
        forum.add("Bata");
        forum.add("Manyavar");
        forum.add("wrogn");
        forum.add("Max");
        forum.add("ShowOff");
        forum.add("PizzaHut");
        forum.add("MetroShoes");


        collection.addAll(forum);
       // collection.sort(forum);
        collection.remove("Gir National Park");
        // collection.removeAll(forum);
        // collection.removeAll(collection);

//            boolean check=collection.isEmpty();
//            System.out.println(check);

//        collection.containsAll(collection);
//        System.out.println(collection.size());
         // collection.clear();

        for(Object str:collection){
            System.out.println(str);
        }
    }
}