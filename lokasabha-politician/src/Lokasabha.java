import com.xworkz.lokasabha.politician.Politician;

public class Lokasabha {

    Politician[] politicians=new Politician[13];

    int index;
    public  boolean getPoliticianName(Politician politician) {
        boolean isNameValid=false;
        if (politician != null) {
            politicians[index++] = politician;
            isNameValid=true;
        }
        else{
            System.out.println("The name not valid");
        }
        return isNameValid;
    }
    public void getPoliticianDetails(){
        for(Politician politician:politicians){
            System.out.println("The politicians details are:"+politician.getPoliticianName());
        }
    }
}
