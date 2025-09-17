package com.xworkz.petcare;

import com.xworkz.petcare.impl.PetDayzImpl;

public class PetCareRunner
{
    public static void main(String[] args) {
        PettCare pettCare=new PetDayzImpl();
        pettCare.feedPet();
        pettCare.groomPet();
        pettCare.walkPet();
    }

}

