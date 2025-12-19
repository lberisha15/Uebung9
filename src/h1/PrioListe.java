package h1;
import java.util.*;
public class PrioListe {
    public ArrayList<Patient> myList;
    public PrioListe() {
        myList = new ArrayList<>();
    }
    public void addPatient (Patient p){
        if(myList.isEmpty()){
            myList.add(0,p);
            return;
        }
        for(int i =0;i<myList.size();i++){
            if(p.prio < myList.get(i).prio){
                myList.add(i,p);
                return;
            }
        }
        myList.add(p);
    }
    public Patient getNextPatient(){
         Patient kopie = myList.get(0);
         myList.remove(0);
        return kopie;
    }
    public int getPosition(Patient p){
        if(myList.contains(p)){
            return myList.indexOf(p);
        }
        return -1;
    }
}
