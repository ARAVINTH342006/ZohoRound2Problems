package com.java.practice.zoho.advance.round3.coding;

import java.util.*;

class Passenger{
    static int idCounter=1;
    int passengerId;
    String name;
    int age;
    String status;

    public Passenger(String name,int age){
        this.passengerId=idCounter++;
        this.name=name;
        this.age=age;
    }
    public String toString(){
        return "ID:"+passengerId+
                "\n========================="+
                "\nName:"+name+
                "\nAge:"+age+
                "\nStatus:"+status+
                "\n=============================";
    }
}
public class TrainBooking {
    private static final int MAX_CONFIRMED=64;
    private static final int MAX_RAC=30;
    private static final int MAX_WAITING_LIST=12;

    private static Queue<Passenger> racQueue=new LinkedList<>();
    private static Queue<Passenger> waitingListQueue=new LinkedList<>();
    private static List<Passenger> confirmedList=new ArrayList<>();

    private static final Map<Integer,Passenger> allPassengers=new HashMap<>();
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        while(true){
            System.out.println("\n===============RailwayBooking=================");
            System.out.println("1.Book Ticket");
            System.out.println("2.Cancel Ticket");
            System.out.println("3.View Booked Tickets");
            System.out.println("4.Print Available Tickets");
            System.out.println("5.Exit");
            System.out.println("=================================================");
            System.out.println("Choose an option=(1,2,3,4,5)");
            int choice= scan.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Name:");
                    String name = scan.next();
                    System.out.println("Enter Age:");
                    int age = scan.nextInt();
                    bookTicket(new Passenger(name, age));
                }
                case 2 -> {
                    System.out.println("Enter Passenger Id to cancel:");
                    int id = scan.nextInt();
                    cancelTicket(id);
                }
                case 3 -> printBookedTickets();
                case 4 -> printAvailabelTickets();
                case 5 -> {
                    System.out.println("Exiting......");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }

    }

    public static void bookTicket(Passenger p){
        if(MAX_CONFIRMED>confirmedList.size()){
            p.status="CONFIRMED";
            confirmedList.add(p);
            allPassengers.put(p.passengerId,p);
            System.out.println("Success! your ticket is CONFIRMED.PassengerID:"+p.passengerId);
        } else if (MAX_RAC> racQueue.size()) {
            p.status="RAC";
            racQueue.add(p);
            allPassengers.put(p.passengerId,p);
            System.out.println("Success! your ticket is RAC.PassengerID:"+p.passengerId);
        } else if (MAX_WAITING_LIST> waitingListQueue.size()) {
            p.status="WAITING_LIST";
            waitingListQueue.add(p);
            allPassengers.put(p.passengerId,p);
            System.out.println("Success! your ticket is WAITING_LIST.PassengerID:"+p.passengerId);
        }
        else{
            System.out.println("sorry! No tickets is available.");
        }
    }

    public static void cancelTicket(int id){
        if(!allPassengers.containsKey(id)){
            System.out.println("Invalid PassangerID.");
            return;
        }
        Passenger p=allPassengers.get(id);
        allPassengers.remove(id);
        switch (p.status) {
            case "CONFIRMED" -> {
                confirmedList.remove(p);
                System.out.println("Cancellation successfully PassengerID:" + p.passengerId);
                if (!racQueue.isEmpty()) {
                    Passenger racPassenger = racQueue.poll();
                    racPassenger.status = "CONFIRMED";
                    confirmedList.add(racPassenger);
                    System.out.println("PassengerID:" + racPassenger.passengerId + "from RAC to CONFIRMED");
                    if (!waitingListQueue.isEmpty()) {
                        Passenger waitingListPassenger = waitingListQueue.poll();
                        waitingListPassenger.status = "RAC";
                        racQueue.add(waitingListPassenger);
                        System.out.println("PassengerID:" + waitingListPassenger.passengerId + "form WAITING_LIST to ROC");
                    }
                }
            }
            case "RAC" -> {
                racQueue.remove(p);
                System.out.println("Cancellation successfully PassengerID:" + p.passengerId);
                if (!waitingListQueue.isEmpty()) {
                    Passenger waitingListPassenger = waitingListQueue.poll();
                    waitingListPassenger.status = "ROC";
                    racQueue.add(waitingListPassenger);
                    System.out.println("PassengerID:" + waitingListPassenger.passengerId + "form WAITING_LIST to ROC");
                }
            }
            case "WAITING_LIST" -> {
                waitingListQueue.remove(p);
                System.out.println("Cancellation successfully PassengerID:" + p.passengerId);
            }
        }
    }
    public static void printBookedTickets(){
        if(allPassengers.isEmpty()){
            System.out.println("No tickets is booking");
            return;
        }
        System.out.println("============================");
        System.out.println("CONFIRMED TICKETS:");
        confirmedList.forEach(System.out::println);
        System.out.println("=============================");
        System.out.println("=============================");
        System.out.println("\nRAC TICKETS:");
        racQueue.forEach(System.out::println);
        System.out.println("=============================");
        System.out.println("=============================");
        System.out.println("\nWAITING_LIST:");
        waitingListQueue.forEach(System.out::println);
        System.out.println("=============================");
    }
    public static void printAvailabelTickets(){
        System.out.println("=======================AVAILABEL TICKETS====================");
        System.out.println("CONFIRMED:"+(MAX_CONFIRMED- confirmedList.size()));
        System.out.println("RAC:"+(MAX_RAC- racQueue.size()));
        System.out.println("WAITING_LIST:"+(MAX_WAITING_LIST- waitingListQueue.size()));
        System.out.println("============================================================");
    }
}
