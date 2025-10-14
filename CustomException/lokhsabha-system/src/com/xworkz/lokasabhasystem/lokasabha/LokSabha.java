package com.xworkz.lokasabhasystem.lokasabha;

import com.xworkz.lokasabhasystem.exception.GetPoliticianNotDoneException;
import com.xworkz.lokasabhasystem.exception.SetPoliticianException;
import com.xworkz.lokasabhasystem.politician.Politician;
import com.xworkz.lokasabhasystem.validator.Validator;

public class LokSabha {

    private Politician politician;
    private Validator validator = new Validator();


    public void setPolitician(Politician politician){
        try{
            if (validator.validate(politician)) {
                this.politician = politician;
                System.out.println("Politician data accepted and stored in LokSabha.");
            } else {
                    throw new SetPoliticianException("Not able to set the politician data");
                //System.out.println("Politician data is invalid, not stored.");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public boolean getPoliticianData() {
        try {
            if (politician != null) {
                System.out.println("=== Politician Details ===");
                System.out.println("ID: " + politician.getPoliticianId());
                System.out.println("Name: " + politician.getPoliticianName());
                System.out.println("Party: " + politician.getPartyName());
                System.out.println("Constituency: " + politician.getConstituency());
                System.out.println("Age: " + politician.getAge());
                System.out.println("State: " + politician.getState());
                return true;
            } else {
                throw new GetPoliticianNotDoneException("Validation not done");

            }
        }
        catch (GetPoliticianNotDoneException e){
            e.printStackTrace();
        }
        return true;
    }

}
