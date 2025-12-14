package com.first;

import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
        
		private List<Taxi> taxis;
		int bookingId=1;
         BookingSystem(int taxiCount){
        	 taxis=new ArrayList<>();
        	 for(int i=1;i<=taxiCount;i++) {
        		 taxis.add(new Taxi(i));
        	 }
         }
         private int calculateCharge(char pickup,char drop) {
        	 int distance=Math.abs(pickup-drop)*15;
        	 int charges=100;
        	 distance-=5;
        	 charges+=distance*10;
        	 return charges;
         }
         Taxi findTaxi(char pickup,int pickupTime) {
        	 List<Taxi> freeTaxies=new ArrayList<>();
        	 for(Taxi t:taxis) {
        		 if(t.isFree(pickup, pickupTime)) {
        			 freeTaxies.add(t);
        		 }
        	 }
        	 if(freeTaxies.isEmpty()) {
        		 return null;
        	 }
        	 int minDistance = java.lang.Integer.MAX_VALUE;
             for(Taxi t:freeTaxies){
            	 int distance=Math.abs(pickup-t.getCurrentSpot());
            	 if(distance<minDistance) {
            		 minDistance=distance;
            	 }
             }
             List<Taxi> closest=new ArrayList<>();
             
             for(Taxi t:freeTaxies) {
            	 int distance=Math.abs(pickup-t.getCurrentSpot());
            	 if(distance==minDistance) {
            		 closest.add(t);
            		 
            	 }
            	 
             }
             Taxi selected=closest.get(0);
             for(Taxi t:closest) {
            	 if(t.getEarnings()<selected.getEarnings()) {
            		 selected=t;            	 }
             }
             return selected;
         }
         
         void bookTaxi(Customer c) {
        	 Taxi selected=findTaxi(c.getPickup(),c.getPickTime());
        	 if(selected==null) {
        		 System.out.println("No Taxi is Available");
        		 return;
        	 }
        	 int travelTime=Math.abs(c.getPickup()-c.getDrop());
        	 int dropTime=c.getPickTime()+travelTime;
        	 
        	 int charges=calculateCharge(c.getPickup(),c.getDrop()) ;
        	 Booking booking=new Booking(bookingId,dropTime,charges,c);
        	 bookingId++;
        	 
        	 selected.assignBookings(booking);
        	 selected.setFreeTime(dropTime);
        	 selected.setEarnings(selected.getEarnings()+charges);
        	 selected.setCurrentSpot(c.getDrop());
        	 System.out.println("Taxi-"+selected.getTaxiId()+"is allocated");
        	 
         }
         
        void displayTaxi() {
        	for(Taxi t:taxis) {
        		System.out.println("Taxi-"+t.getTaxiId()+"        Total Earning : "+t.getEarnings());
        		System.out.println("Booking Id\t Customer ID\t From \t To \tPickup Time\t Drop Time");
        		for(Booking b:t.getBookings()) {
        			System.out.println(b.getBookingId()+"\t\t"+b.getCustomerId()+"\t\t"+b.getPickupPoint()+"\t\t"+b.getDropPoint()+"\t\t"+b.getPickupTime()+"\t\t"+b.getDropTime()+"\t\t");
        				
        		}
        		System.out.println();
        	}
        }
         
         
         
         
}
