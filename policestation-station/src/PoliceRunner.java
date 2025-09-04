import com.xworkz.police.Police;

public class PoliceRunner {
    public static void main(String args[]){

        Police police=new Police();
        police.setPoliceName("KempeGowda");

        Police police1=new Police();
        police1.setPoliceName("SooryaNarayan");

        Police police2=new Police();
        police2.setPoliceName("Surya");

        Police police3=new Police();
        police3.setPoliceName("Raj");

        Police police4=new Police();
        police4.setPoliceName("Sri Ram");

        Police police5=new Police();
        police5.setPoliceName("Sajan");


        PoliceStation policeStation=new PoliceStation();

        policeStation.getPoliceName(police);
        policeStation.getPoliceName(police1);
        policeStation.getPoliceName(police2);
        policeStation.getPoliceName(police3);
        policeStation.getPoliceName(police4);
        policeStation.getPoliceName(police5);

        policeStation.getPoliceDetails();

    }
}
