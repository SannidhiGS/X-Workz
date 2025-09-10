import com.xworkz.police.Police;
import constant.Gender;
import lombok.Getter;

public class PoliceStation {
   public PoliceStation(int size){
       polices=new Police[size];
   }
   public Police[] polices;
   int index;

   public boolean addPatient(Police police){
       boolean isPoliceAdded=false;
       if(police!=null){
           polices[index++]=police;
           isPoliceAdded=true;
       }
       else{
           System.out.println("Invalid data");
       }
       return isPoliceAdded;
   }

   public void getAllPoliceDetails(){
       System.out.println("All the police details are: ");
       for(Police police:polices){
           if(police!=null){
               System.out.println("The police id "+police.getPoliceId());
               System.out.println("The police name is " +police.getPoliceName());
               System.out.println("The police rank is "+police.getRank());
               System.out.println("The police department "+police.getDepartment());
               System.out.println("The police gender "+police.getGender());
               System.out.println("The police age is"+police.getAge());

               System.out.println("----------------------------------------");
           }
       }
   }

   public String updateNameById(int Id, String pName) {
       if(Id!=0){
           for(Police police:polices){
               if (Id==police.getPoliceId()){
                   police.setPoliceName(pName);
               }
           }
           if(Id==0){
               System.out.println("The police id not found");
           }
       }
       return pName;
   }

   public int updateAgeById(int newAge,int id ){
       if(id!=0){
           for(Police police:polices){
               if (id==police.getPoliceId()){
                   police.setAge(newAge);
               }
           }
           if (id==0){
               System.out.println("Id not found");
           }
       }
       return newAge;
   }

   public String updateRankById(int id,String newRank){
       if(id!=0){
           for(Police police:polices){
               if(id==police.getPoliceId()) {
                   police.setRank(newRank);
               }
           }
       }
       if (id==0){
           System.out.println("Id not found");
       }
       return newRank;
   }

   public String updateDepartmentById(int id,String newDept){
       if(id!=0){
           for(Police police:polices){
               if(id==police.getPoliceId()) {
                   police.setDepartment(newDept);
               }
           }
       }
       if(id==0){
           System.out.println("The id not found");
       }
       return newDept;
   }

   public Gender updateGenderById(int id,Gender uGender){
       if(id!=0){
           for(Police police:polices){
               if (id==police.getPoliceId()){
                   police.setGender(uGender);
               }
           }
       }
       return uGender;
   }

   public String getPoliceNameById(int id){
       String policeName=null;
       for (Police police:polices){
           if(id==police.getPoliceId()) {
               policeName = police.getPoliceName();
           }
       }
       if(id==0){
           System.out.println("The name not found");
       }
       return policeName;
   }

   public String getRankId(int id){
       String nRank=null;
       for(Police police:polices){
           if(id== police.getPoliceId()){
               nRank=police.getRank();
           }
           if(id==0){
               System.out.println("The name not found");
           }
       }
       return nRank;
   }

    public String getDept(int id){
        String dept=null;
        for(Police police:polices){
            if(id== police.getPoliceId()){
                dept=police.getDepartment();
            }
            if(id==0){
                System.out.println("The name not found");
            }
        }
        return dept;
    }

    public Gender getGend(int id){
        Gender gend=null;
        for(Police police:polices){
            if(id== police.getPoliceId()){
                gend=police.getGender();
            }
            if(id==0){
                System.out.println("The name not found");
            }
        }
        return gend;
    }
}
