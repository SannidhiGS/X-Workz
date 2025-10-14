package com.xworkz.collection;

import java.util.*;

public class CityRunner {
    public static void main(String[] args) {
     // List<String> area=new ArrayList();

        Set area=new HashSet();
        area.add("Jayanagar");
        area.add("Rajajinagar");
        area.add("Padmanabhanagar");
        area.add("Katriguppe");
        area.add("Kamakya");
        area.add("Sadashivanagar");
        area.add("Shivajinagar");
        area.add("banshankari");
        area.add("Shantinagr");
        area.add("Ashokanagar");
        area.add("Ashokanagar");
        area.add("Ashokanagar");
        area.add("Ashokanagar");
        area.add(null);
        area.add("Yashavanthpur");
        area.add("okalipuram");
        area.add("Basavangudi");
        area.add("B.T.M Layout");
        area.add("Electronic city");
        area.add("Goravnagar");
        area.add("Hebbal");
        area.add("Yelahanka");
        area.add("Koramangal");
        area.add("Malleshwaram");

       // Collections.sort(area);

        for(Object place:area){
            System.out.println(place);
        }
    }
}
