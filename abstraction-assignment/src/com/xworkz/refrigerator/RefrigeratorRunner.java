package com.xworkz.refrigerator;

import com.xworkz.refrigerator.impl.LGImpl;

public class RefrigeratorRunner
{
    public static void main(String[] args) {
        Refrigerator refrigerator=new LGImpl();
        refrigerator.setTemperature();
        refrigerator.lockDoor();
        refrigerator.defrost();
    }
}
