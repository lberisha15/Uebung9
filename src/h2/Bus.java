package h2;
import java.util.*;
public class Bus {
    public ArrayList<Passenger> passengers;
    public Bus(){
        passengers = new ArrayList<>();
    }
    public void enterBus(Passenger p){
        passengers.add(p);
    }
    private void exitBus(){
       for (int i=0;i<passengers.size();i++){
           if(passengers.get(i).visited == passengers.get(i).planned ){
               passengers.remove(i);
               i--;
           }
       }
    }
    public void nextStop(Passenger[] boarding){
        for (int i=0;i<passengers.size();i++){
            passengers.get(i).visited = passengers.get(i).visited +1;
        }
        exitBus();
        for (int i=0;i<boarding.length;i++){
            enterBus(boarding[i]);
        }
    }
    public void nextStop(){
        for (int i=0;i<passengers.size();i++){
            passengers.get(i).visited = passengers.get(i).visited +1;
        }
        exitBus();
    }
    public ArrayList<Passenger> findPassengersWithoutTickets(){
        ArrayList<Passenger> noticket = new ArrayList<>();
        for (int i=0;i<passengers.size();i++){
            if(passengers.get(i).ticket == false){
                noticket.add(passengers.get(i));
                passengers.remove(i);
                i--;
            }
        }
        return noticket;
    }
    public void transferPassengers (Bus otherBus,String[] passengerNames){
        for (int i=0;i<passengerNames.length;i++){
            for(int j=0;j<passengers.size();j++){
                if (passengers.get(j).name.equals(passengerNames[i])){
                    otherBus.enterBus(passengers.get(j));
                    passengers.remove(j);
                    j--;
                }
            }
        }
    }

}
