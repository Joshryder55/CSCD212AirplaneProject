import Airport.Airport;
import Airport.Seattle;
import Airport.Denver;
import Airport.Spokane;
import Airline.Airline;
import Airline.Alaska;
import Airline.Delta;
import Flight.Flight;
import Reservation.Reservation;
import Reservation.Reservation.*;
import Ticket.Decorators.CheckedBags;
import Ticket.Decorators.Class;
import Ticket.Decorators.Seat;
import Ticket.TicketInterface.BasicTicket;
import Ticket.TicketInterface.Ticket;
import Airplane.Airplane;
import Airplane.BombardierQ400;
import Airplane.Boeing737;
import java.time.LocalDate;

import java.util.Scanner;


/**
 *
 *
 * Need to make Edge cases for each method, and write Tests for the program ~20 Tests
 *
 *
 */


public class Main {
    public static void main(String[] args) {
        String name;

        int checkedBags = 0;
        int totalCheckedBags = 0;
        String classUpgrade;
        int destination;
        Airplane plane;
        Airline airline;
        int classType = 0;
        String seatNumber = "General";
        String boardingClass = "N/A";
        LocalDate today = LocalDate.now();
        Airport dest1;
        Airport departure = new Spokane();
        ReservationBuilder res = new ReservationBuilder();
        String additionalTicket = "yes";

            Scanner sc = new Scanner(System.in);



            /**
             * Get input for desired Destination and assign to int field, use if statements to correlate
             * numbers entered with destination.
             */
            System.out.println("Where would you like to travel? \n" +
                    "Enter the corresponding number with desired travel location: \n" +
                    "1.) Seattle - SeaTac   2.)Denver - Den");
            destination = sc.nextInt();
            sc.nextLine();
            if (destination == 1) {
                dest1 = new Seattle();
                plane = new BombardierQ400();
                res.setAirplane(plane);
                airline = new Alaska();
                res.setAirline(airline);
                plane.prepSeats(plane.getRows(), plane.getSeatsPerRow());
                seatNumber = "Open-Seating";
                res.setDestinationAirport("Seattle - SeaTac");
                res.setFlightDateTime("Flight Time: 1:30 P.M.  Flight Date: 2025/3/19");
            } else {
                dest1 = new Denver();
                plane = new Boeing737();
                res.setAirplane(plane);
                airline = new Delta();
                res.setAirline(airline);
                plane.prepSeats(plane.getRows(), plane.getSeatsPerRow());
                res.setDestinationAirport("Denver - Den");
                res.setFlightDateTime("Flight Time: 4:00 P.M.  Flight Date: 2025/4/20");
            }
            res.setSourceAirport("Spokane - GEG");

            while (additionalTicket.equalsIgnoreCase("yes")) {
                Ticket ticket = new BasicTicket();
                System.out.println("To begin please enter your name.");
                name = sc.nextLine();

                /**
                 * Initializing ticket object, and asking if user wants to upgrade class, if 'y' is selected
                 * we get input for upgrade level and update ticket. Base class is Economy
                 */
                if (airline.getName().equalsIgnoreCase("Delta Airlines")) {
                System.out.println("Hello " + name + "! Would you like to upgrade to First-Class (+$250) or Business(+$100)? \n" +
                        "Yes / No");
                classUpgrade = sc.nextLine();
                if (classUpgrade.equalsIgnoreCase("yes")) {
                    System.out.println(
                            "Enter '1' for First-Class or '2' for Business");//need while loop or sumthin for all questions
                    classType = sc.nextInt();
                    sc.nextLine();
                }

                    if (classType == 1) { //first class
                        classUpgrade = "First-Class";
                        seatNumber = plane.bookSeat(classUpgrade);
                        boardingClass = "Group 1";
                    } else if (classType == 2) { //Business
                        classUpgrade = "Business";
                        seatNumber = plane.bookSeat(classUpgrade);
                        boardingClass = "Group 2";
                    } else { //Economy
                        classUpgrade = "Economy";
                        seatNumber = plane.bookSeat(classUpgrade);
                        boardingClass = "Group 3";
                    }
                }

                ticket = new Class(name, ticket, classType);
                ticket = new Seat(name, ticket, seatNumber);

                //Ask for amount of checked bags, and add to Ticket Object
                System.out.println("How many checked bags do you have?");
                checkedBags = sc.nextInt();
                sc.nextLine();
                totalCheckedBags += checkedBags;
                ticket = new CheckedBags(name, ticket, checkedBags);

                System.out.println("Name: " + name);
                System.out.println(airline.getName() + " - Airplane: " + plane.getModel());
                System.out.println("Today's Date: " + today);
                System.out.println("Boarding Group: " + boardingClass);
                System.out.println("Departure Airport: " + departure.getCityName() + " - " + departure.getAirportCode());
                System.out.println("Destination Airport: " + dest1.getCityName() + " - " + dest1.getAirportCode());
                System.out.println(ticket.getDescription());
                //board time
                //boarding class
                System.out.println("Ticket Cost: $" + ticket.getCost() + "\n");


                res.addTicket(ticket);

                System.out.println("Would you like to add another ticket to the Reservation?");
                additionalTicket = sc.nextLine();
            }

            Reservation reservation = res.build();
            System.out.println("You're In! Here's information about your Reservation!");
            System.out.println("Airline: " + reservation.getAirline().getName());
            System.out.println("Airplane: " + reservation.getAirplane().getModel());
            System.out.println(reservation.getFlightDateTime());
            System.out.println("Departure Airport: " + reservation.getSourceAirport());
            System.out.println("Destination Airport: " + reservation.getDestinationAirport());
            System.out.println("Tickets: " + reservation.getTickets().size());
            System.out.println("Total Cost: $" + reservation.getTotalCost() + "\n");

            try{
                Thread.sleep(5000);
            }catch(InterruptedException e){
                System.out.println("Error occured while pausing");
                e.printStackTrace();
            }

            Flight flight = new Flight();
            System.out.println(flight.loadBaggage(totalCheckedBags));
            try{
                Thread.sleep(3000);
            }catch(InterruptedException e){
                System.out.println("Error occured while pausing");
                e.printStackTrace();
            }

            if (reservation.getAirline().getName().equalsIgnoreCase("Delta Airlines")) {
                flight.boardingProcess();
            }
            System.out.println("\n");

            System.out.println(flight.fly(dest1.getCityName()));



        /**
         * When calling ticket to be built follow template:
         * Name: ----
         * Airline: -- Airplane: --
         * Date: Month, Day, Year
         * From:            To:
         * -----           -----
         * Board Time:----
         * Boarding Class: ----
         * Class:          Seat:
         * ---             ---
         * Checked Bags: -----
         */
    }
}