package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class ForumRunner {
    public static void main(String[] args) {
        Forum forum=new Forum(1,"lifestyle");
        Forum forum1=new Forum(2,"Zara");
        Forum forum2=new Forum(3,"KFC");
        Forum forum3=new Forum(4,"Mac");
        Forum forum4=new Forum(5,"Fogg");
        Forum forum5=new Forum(6,"FastTrack");
        Forum forum6=new Forum(7,"H&M");
        Forum forum7=new Forum(8,"WaterGirl");
        Forum forum8=new Forum(9,"Manyavar");
        Forum forum9=new Forum(10,"Dominos");
        Forum forum10=new Forum(11,"PizzaHut");
        Forum forum11=new Forum(12,"BurgerKing");
        Forum forum12=new Forum(13,"Monaco");
        Forum forum13=new Forum(14,"Funtura");
        Forum forum14=new Forum(15,"Puma");
        Forum forum15=new Forum(16,"MetroShoes");
        Forum forum16=new Forum(17,"Unlimited");
        Forum forum17=new Forum(18,"GoodGudi");
        Forum forum18=new Forum(19,"lenskart");
        Forum forum19=new Forum(20,"Libass");

        List<Forum> mall=new ArrayList<>();
        mall.add(forum);
        mall.add(forum1);
        mall.add(forum2);
        mall.add(forum3);
        mall.add(forum4);
        mall.add(forum5);
        mall.add(forum6);
        mall.add(forum7);
        mall.add(forum8);
        mall.add(forum9);
        mall.add(forum10);
        mall.add(forum11);
        mall.add(forum12);
        mall.add(forum13);
        mall.add(forum14);
        mall.add(forum15);
        mall.add(forum16);
        mall.add(forum17);
        mall.add(forum18);
        mall.add(forum19);

       // System.out.println(mall);
        for (Forum f : mall) {
            System.out.println(f);
        }

        // for (Object mall:forum)
    }
}
