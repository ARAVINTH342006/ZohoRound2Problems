package com.java.practice.zoho.advance.round3.coding;

import java.util.*;

class Taxi{
    int cabID;
    char currentPoint='A';
    int totalEarning=0;

    List<Booking> bookings=new ArrayList<>();

    public Taxi(int cabID){
        this.cabID=cabID;
    }

    public boolean isAvailable(int pickUpTime){
        if(bookings.isEmpty()) return true;
        else{
            Booking lastBooking=bookings.get(bookings.size()-1);
            return lastBooking.dropTime<pickUpTime;
        }
    }
    public int calculateEarning(char from,char to){
        int distance=Math.abs(to-from)*5;
        return 100+Math.max(0,(distance-5)*10);
    }

    public void addBooking(Booking booking){
        bookings.add(booking);
        totalEarning+=booking.amount;
        currentPoint=booking.to;
    }

    public String toString(){
        return "|================|"+"\ncabID:"+cabID+
                "\ncurrentPoint:"+currentPoint+
                "\ntotalEarning:"+totalEarning;
    }
}

class Booking{
    int customerID;
    int bookingID;
    int pickUpTime;
    int dropTime;
    int amount;
    char from;
    char to;
    public Booking(int customerID,int bookingID,int pickUpTime,int dropTime,int amount,char from,char to){
        this.customerID=customerID;
        this.bookingID=bookingID;
        this.amount=amount;
        this.pickUpTime=pickUpTime;
        this.dropTime=dropTime;
        this.from=from;
        this.to=to;
    }
}

public class CabBooking {
    private static int customerCounter=1;
    private static List<Taxi> taxis=new ArrayList<>();
    static Scanner scan=new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter number of Cab:");
        int numberOfCab= scan.nextInt();
        initializeCab(numberOfCab);
        while (true){
            System.out.println("==============CabBooking==============");
            System.out.println("1.BookCab.");
            System.out.println("2.DisplayCabDetails.");
            System.out.println("3.Exit....");
            System.out.println("======================================");
            System.out.println("Enter the choice:");
            int choice = scan.nextInt();
            switch (choice){
                case 1->{
                    bookCab();
                }
                case 2->{
                    diplayCabDetails();
                }
                case 3->{
                    System.out.println("Exiting.......");
                    return;
                }
                default -> {
                    System.out.println("Invaild Choice.");
                }
            }
        }
    }
    public static void initializeCab(int numberOfCab){
        for(int cabID=1;cabID<=numberOfCab;++cabID){
            taxis.add(new Taxi(cabID));
        }
    }
    public static void bookCab(){
        int customerID=customerCounter++;
        System.out.println("Enter Pickup Point (A-F):");
        char pickup=scan.next().toUpperCase().charAt(0);
        System.out.println("Enter Drop Point (A-F):");
        char drop=scan.next().toUpperCase().charAt(0);
        System.out.println("Pickup Time:");
        int pickUpTime=scan.nextInt();
        Taxi selectedTaxi=null;
        int minDistance=Integer.MAX_VALUE;
        for(Taxi taxi:taxis){
            if(taxi.isAvailable(pickUpTime)){
                int distance=Math.abs(taxi.currentPoint-pickup);
                if(distance<minDistance || ((distance==minDistance)  && (taxi.totalEarning<selectedTaxi.totalEarning))) {
                    minDistance=distance;
                    selectedTaxi=taxi;
                }
            }
        }
        if(selectedTaxi==null){
            System.out.println("Booking rejected..No taxi is avalable now.");
            return;
        }
        int dropTime=pickUpTime+Math.abs(drop-pickup);
        int amount=selectedTaxi.calculateEarning(pickup,drop);
        int bookingID=(selectedTaxi.bookings.size())+1;
        Booking booking=new Booking(customerID,bookingID,pickUpTime,dropTime,amount,pickup,drop);
        selectedTaxi.addBooking(booking);
        System.out.println("Taxi-"+selectedTaxi.cabID+"is allocated.");
    }
    public static void diplayCabDetails(){
        taxis.forEach(System.out::println);
    }
}
