import java.util.ArrayList;
import java.util.List;
public class Taxi{
    static int taxiId=0;
    int id,freeTime,Totalearning;
    char currentSpot;
    List<String> trip;

    public Taxi(){
        taxiId++;
        id = taxiId;
        freeTime = 6;
        Totalearning = 0;
        currentSpot = 'a';
        trip=new ArrayList<>();
    }

    public  void setTaxiDetails(int freeTime,char currentSpot,int Totalearning,String trip) {
        this.freeTime=freeTime;
        this.currentSpot=currentSpot;
        this.Totalearning=Totalearning;
        this.trip.add(trip);
    }
    public  void printTaxiDetails() {
          System.out.println("Taxi id:"+this.id+" free time: "+ this.freeTime+" currentSpot:"+ this.currentSpot+" Total earning: "+this.Totalearning);

    }
}