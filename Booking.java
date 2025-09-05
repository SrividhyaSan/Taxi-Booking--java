import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
// import TaxiBooking.Taxi;

public class Booking {
    public static void main(String[] args) {
        // Taxi Created
        List<Taxi> taxi = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            taxi.add(new Taxi());
        }
        int id=1;
        while (true) {
            System.out.println("Taxi Booking :1 \nTaxi Details : 2 \nEnter ur choice: ");
            Scanner sc = new Scanner(System.in);
            int  c = sc.nextInt();
            switch (c) {
                case 1: {
                    System.err.println("enter pick up time: ");
                    int pickuptm = sc.nextInt();
                    System.err.println("enter pick up point: ");
                    char pickuppt = sc.next().charAt(0);
                    System.err.println("enter drop point: ");
                    char droppt = sc.next().charAt(0);
        if (pickuppt >= 'a' && pickuppt <= 'f' && droppt >= 'a' && droppt <= 'f') {
                        List<Taxi> freeTaxis = getFreeTaxi(taxi, pickuppt, pickuptm);
                        // Collections.sort(freeTaxis, (a, b) -> a.Totalearning - b.Totalearning);
                        bookTaxi(freeTaxis, pickuppt, pickuptm, droppt, id++);
                    } else System.out.println("Invalid pickuP point ");
                    break;
                }
                case 2:{
                    System.out.println("Taxi Details:");
                    for(Taxi t: taxi){
                        t.printTaxiDetails();
                    }
                    System.out.println("Taxi Details:");
                    for(Taxi t:taxi){
                        System.out.println(t.trip);
                    }
                    break;
                }
            }
        }
    }

    //  Free Taxis created
    private static List<Taxi> getFreeTaxi(List<Taxi> taxi, char pickuppt, int pickuptm) {
        // throw new UnsupportedOperationException("Not supported yet.");
        List<Taxi> freeTaxis = new ArrayList<>();
        for (Taxi t : taxi) {
            if (t.freeTime <= pickuptm && t.freeTime + Math.abs(t.currentSpot - pickuppt) <= pickuptm) {
                freeTaxis.add(t);
            }
        }
        return freeTaxis;
    }

    public static void bookTaxi(List<Taxi> freeTaxis, char pickuppt, int pickuptm, char droppt, int id) {
        Taxi booked = null;
        int min = 9999;
        for (Taxi t : freeTaxis) {
            int distTaxiCust = Math.abs(t.currentSpot - pickuppt) * 15;
            if (distTaxiCust < min) {
                min = distTaxiCust;
                booked = t;
            }
        }
        int distPickDrop = Math.abs(pickuppt - droppt) * 15;
        int earning = 100 + (distPickDrop - 5) * 10;
        booked.freeTime =pickuptm +Math.abs(pickuppt-droppt);
        String trip = "Taxi id: "+ booked.id +   " cust id:  " + id + " pick tm: " + pickuptm + 
            " pick pt: " + pickuppt + " drop pt: " + droppt + " drop time: " + booked.freeTime;
        booked.setTaxiDetails(booked.freeTime, droppt, booked.Totalearning + earning, trip);
        System.out.println("Taxi "+booked.id+" is booked.");
    }

}

