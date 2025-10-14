package com.xworkz.collection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ForumMallRunner {
    public static void main(String[] args) {
       // Collection forum=new ArrayList();
        List forum=new ArrayList();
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

        ArrayList list=new ArrayList();
        list.add("Mango");
        list.trimToSize();

        //System.out.println(forum);

        List mantri=new ArrayList<>();
        mantri.add("BurBerry");
        mantri.add("Puma");
        mantri.add("Louis");
        mantri.add("Gucci");

        forum.add("Haldiram");
        forum.add(0,"TomFord");
        forum.addAll(2,mantri);
        forum.addAll(mantri);

        forum.remove(1);
        forum.remove("Dominos");
        //forum.removeAll(mantri);
       // forum.get(1);


        for(Object mall:forum){
            System.out.println(mall);
        }
    }
}
