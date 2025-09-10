import com.xworkz.lokasabha.politician.Politician;


public class Loksabha {
    public Loksabha(int size){
        politicians = new Politician[size];
    }

    public Politician[] politicians;
    int index;

    public boolean addPolitician(Politician politician){
        boolean isAdded = false;
        if(politician != null){
            politicians[index++] = politician;
            isAdded = true;
        } else {
            System.out.println("Invalid data");
        }
        return isAdded;
    }

    public void getAllPoliticianDetails(){
        System.out.println("All the politician details are:");
        for(Politician politician : politicians){
            if(politician != null){
                System.out.println("Politician ID: " + politician.getPoliticianId());
                System.out.println("Name: " + politician.getName());
                System.out.println("Party: " + politician.getParty());
                System.out.println("State: " + politician.getState());
                System.out.println("Constituency: " + politician.getConstituency());
                System.out.println("Age: " + politician.getAge());
                System.out.println("----------------------------------");
            }
        }
    }

    public String updateNameById(int id, String name){
        if(id != 0){
            for(Politician politician : politicians){
                if(id == politician.getPoliticianId()){
                    politician.setName(name);
                }
            }
        }
        return name;
    }

    public String updatePartyById(int id, String party){
        if(id != 0){
            for(Politician politician : politicians){
                if(id == politician.getPoliticianId()){
                    politician.setParty(party);
                }
            }
        }
        return party;
    }

    public String updateStateById(int id, String state){
        if(id != 0){
            for(Politician politician : politicians){
                if(id == politician.getPoliticianId()){
                    politician.setState(state);
                }
            }
        }
        return state;
    }

    public String updateConstituencyById(int id, String constituency){
        if(id != 0){
            for(Politician politician : politicians){
                if(id == politician.getPoliticianId()){
                    politician.setConstituency(constituency);
                }
            }
        }
        return constituency;
    }

    public int updateAgeById(int id, int age){
        if(id != 0){
            for(Politician politician : politicians){
                if(id == politician.getPoliticianId()){
                    politician.setAge(age);
                }
            }
        }
        return age;
    }

    public String getNameById(int id){
        String name = null;
        for(Politician politician : politicians){
            if(id == politician.getPoliticianId()){
                name = politician.getName();
            }
        }
        return name;
    }

    public String getPartyById(int id){
        String party = null;
        for(Politician politician : politicians){
            if(id == politician.getPoliticianId()){
                party = politician.getParty();
            }
        }
        return party;
    }

    public String getStateById(int id){
        String state = null;
        for(Politician politician : politicians){
            if(id == politician.getPoliticianId()){
                state = politician.getState();
            }
        }
        return state;
    }

    public String getConstituencyById(int id){
        String constituency = null;
        for(Politician politician : politicians){
            if(id == politician.getPoliticianId()){
                constituency = politician.getConstituency();
            }
        }
        return constituency;
    }

    public int getAgeById(int id){
        int age = 0;
        for(Politician politician : politicians){
            if(id == politician.getPoliticianId()){
                age = politician.getAge();
            }
        }
        return age;
    }

    public boolean isPoliticianExistById(int id){
        for(Politician politician : politicians){
            if(politician != null && politician.getPoliticianId() == id){
                return true;
            }
        }
        return false;
    }

    public int getTotalPoliticians(){
        return index;
    }
}
