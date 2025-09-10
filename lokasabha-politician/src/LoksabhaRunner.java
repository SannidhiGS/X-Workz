import com.xworkz.lokasabha.politician.Politician;



import java.util.Scanner;

public class LoksabhaRunner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of politician details you want to enter");
        int size = sc.nextInt();

        Loksabha loksabha = new Loksabha(size);

        System.out.println("The available politician slots are " + loksabha.politicians.length);

        for(int i = 0; i < size; i++){
            Politician politician = new Politician();

            System.out.println("Enter the politician ID");
            politician.setPoliticianId(sc.nextInt());

            System.out.println("Enter the politician name");
            politician.setName(sc.next());

            System.out.println("Enter the party name");
            politician.setParty(sc.next());

            System.out.println("Enter the state");
            politician.setState(sc.next());

            System.out.println("Enter the constituency");
            politician.setConstituency(sc.next());

            System.out.println("Enter the age");
            politician.setAge(sc.nextInt());

            loksabha.addPolitician(politician);
        }

        loksabha.getAllPoliticianDetails();

        loksabha.updateNameById(1, "Modi");
        loksabha.updatePartyById(1, "BJP");
        loksabha.updateStateById(1, "Gujarat");
        loksabha.updateConstituencyById(1, "Varanasi");
        loksabha.updateAgeById(1, 74);

        loksabha.getAllPoliticianDetails();

        System.out.println("Enter the id to fetch the name:");
        String name = loksabha.getNameById(sc.nextInt());
        System.out.println(name);

        System.out.println("Enter the id to fetch the party:");
        String party = loksabha.getPartyById(sc.nextInt());
        System.out.println(party);

        System.out.println("Enter the id to fetch the state:");
        String state = loksabha.getStateById(sc.nextInt());
        System.out.println(state);

        System.out.println("Enter the id to fetch the constituency:");
        String constituency = loksabha.getConstituencyById(sc.nextInt());
        System.out.println(constituency);

        System.out.println("Enter the id to fetch the age:");
        int age = loksabha.getAgeById(sc.nextInt());
        System.out.println(age);

        System.out.println("Is politician with ID 1 exists:");
        boolean exists = loksabha.isPoliticianExistById(1);
        System.out.println(exists);

        System.out.println("Total politicians added:");
        int total = loksabha.getTotalPoliticians();
        System.out.println(total);
    }
}
