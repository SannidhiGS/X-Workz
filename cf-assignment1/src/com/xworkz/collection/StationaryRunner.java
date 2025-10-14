package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class StationaryRunner {
    public static void main(String[] args) {

        Stationary item1 = new Stationary(1, "Pen");
        Stationary item2 = new Stationary(2, "Pencil");
        Stationary item3 = new Stationary(3, "Eraser");
        Stationary item4 = new Stationary(4, "Sharpener");
        Stationary item5 = new Stationary(5, "Notebook");
        Stationary item6 = new Stationary(6, "Marker");
        Stationary item7 = new Stationary(7, "Highlighter");
        Stationary item8 = new Stationary(8, "Glue Stick");
        Stationary item9 = new Stationary(9, "Stapler");
        Stationary item10 = new Stationary(10, "Scissors");
        Stationary item11 = new Stationary(11, "Ruler");
        Stationary item12 = new Stationary(12, "Calculator");
        Stationary item13 = new Stationary(13, "Sticky Notes");
        Stationary item14 = new Stationary(14, "File Folder");
        Stationary item15 = new Stationary(15, "Envelope");
        Stationary item16 = new Stationary(16, "Paper Clips");
        Stationary item17 = new Stationary(17, "Correction Fluid");
        Stationary item18 = new Stationary(18, "Whiteboard Marker");
        Stationary item19 = new Stationary(19, "Notebook Binder");
        Stationary item20 = new Stationary(20, "Stamp Pad");

        List<Stationary> items = new ArrayList<>();
        items.add(item1);
        items.add(item2);
        items.add(item3);
        items.add(item4);
        items.add(item5);
        items.add(item6);
        items.add(item7);
        items.add(item8);
        items.add(item9);
        items.add(item10);
        items.add(item11);
        items.add(item12);
        items.add(item13);
        items.add(item14);
        items.add(item15);
        items.add(item16);
        items.add(item17);
        items.add(item18);
        items.add(item19);
        items.add(item20);

        for (Stationary item : items) {
            System.out.println(item);
        }
    }
}
