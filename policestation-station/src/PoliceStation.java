import com.xworkz.police.Police;

public class PoliceStation {
    int index;
    Police[] polices=new Police[6];



    public  boolean getPoliceName(Police police){
        boolean isPoliceName=false;

        if(police!=null){
            polices[index++]=police;
            isPoliceName=true;
        }
        else{
            System.out.println("The police name not registered");
        }
        return isPoliceName;
    }

    public void getPoliceDetails(){
        for(Police police:polices){
            System.out.println("The police names are: "+police.getPoliceName());
        }
    }
}
