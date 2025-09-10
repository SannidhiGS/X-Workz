import com.xworkz.police.Police;
import constant.Gender;

import java.util.Scanner;

public class PoliceRunner {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of police detail u want to enter");
        int size=sc.nextInt();

        PoliceStation policeStation=new PoliceStation(size);

        System.out.println("The available police are"+policeStation.polices.length);

        for(int i=0;i<size;i++){
            Police police=new Police();

            System.out.println("Enter the police ID");
            police.setPoliceId(sc.nextInt());

            System.out.println("Enter the police name");
            police.setPoliceName(sc.next());

            System.out.println("Enter the police rank");
            police.setRank(sc.next());

            System.out.println("Enter the police department");
            police.setDepartment(sc.next());

            System.out.println("Enter the police gender");
            police.setGender(Gender.valueOf(sc.next().toUpperCase()));

            System.out.println("Enter the police age");
            police.setAge(sc.nextInt());

            policeStation.addPatient(police);
        }
        policeStation.getAllPoliceDetails();
        policeStation.updateNameById(1,"ram");
        policeStation.updateAgeById(1,27);
        policeStation.updateRankById(1,"78AIR");
        policeStation.updateDepartmentById(1,"traffic");
        policeStation.updateGenderById(1,Gender.MALE);
        policeStation.getAllPoliceDetails();

        System.out.println("Enter the id to fetch the name:");
        String policeN=policeStation.getPoliceNameById(sc.nextInt());
        System.out.println(policeN);

        System.out.println("Enter the id to fetch the rank:");
        String rank = policeStation.getRankId(sc.nextInt());
        System.out.println(rank);

        System.out.println("Enter the id to fetch the department:");
        String dept = policeStation.getDept(sc.nextInt());
        System.out.println(dept);

        System.out.println("Enter the id to fetch the gender:");
        Gender gend = policeStation.getGend(sc.nextInt());
        System.out.println(gend);


    }
}
