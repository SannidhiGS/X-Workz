package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class InstitutionRunner {
    public static void main(String[] args) {

        Institution inst1 = new Institution(1, "IIT Bangalore", "Engineering");
        Institution inst2 = new Institution(2, "NIMHANS", "Medical");
        Institution inst3 = new Institution(3, "Christ University", "University");
        Institution inst4 = new Institution(4, "Mount Carmel College", "College");
        Institution inst5 = new Institution(5, "St. Joseph's College", "College");
        Institution inst6 = new Institution(6, "RV College of Engineering", "Engineering");
        Institution inst7 = new Institution(7, "Bangalore University", "University");
        Institution inst8 = new Institution(8, "Presidency College", "College");
        Institution inst9 = new Institution(9, "Indian Institute of Science", "Research");
        Institution inst10 = new Institution(10, "Jain University", "University");
        Institution inst11 = new Institution(11, "BMS College of Engineering", "Engineering");
        Institution inst12 = new Institution(12, "St. Francis College", "College");
        Institution inst13 = new Institution(13, "Mount Carmel Institute", "College");
        Institution inst14 = new Institution(14, "NMKRV College", "College");
        Institution inst15 = new Institution(15, "M. S. Ramaiah Institute", "Engineering");
        Institution inst16 = new Institution(16, "Dayananda Sagar College", "Engineering");
        Institution inst17 = new Institution(17, "Bangalore Medical College", "Medical");
        Institution inst18 = new Institution(18, "Oxford College of Science", "College");
        Institution inst19 = new Institution(19, "KLE College", "College");
        Institution inst20 = new Institution(20, "Mount Carmel PU College", "Pre-University");

        List<Institution> institutions = new ArrayList<>();
        institutions.add(inst1);
        institutions.add(inst2);
        institutions.add(inst3);
        institutions.add(inst4);
        institutions.add(inst5);
        institutions.add(inst6);
        institutions.add(inst7);
        institutions.add(inst8);
        institutions.add(inst9);
        institutions.add(inst10);
        institutions.add(inst11);
        institutions.add(inst12);
        institutions.add(inst13);
        institutions.add(inst14);
        institutions.add(inst15);
        institutions.add(inst16);
        institutions.add(inst17);
        institutions.add(inst18);
        institutions.add(inst19);
        institutions.add(inst20);

        for (Institution inst : institutions) {
            System.out.println(inst);
        }
    }
}
