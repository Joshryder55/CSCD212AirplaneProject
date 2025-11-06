package Reservation;

import Airplane.Airplane;
import Airline.Airline;
import Ticket.TicketInterface.Ticket;

import java.util.ArrayList;
import java.util.List;

/**
 * Reservation class shows the builder pattern and puts together a reservation
 */
public class Reservation {
    private Airline airline;
    private Airplane airplane;
    private List<Ticket> tickets;
    private double totalCost;
    private String sourceAirport;
    private String destinationAirport;
    private String flightDateTime;
    private int numberOfLayovers;

    /**
     * private constructor which adds total ticket amount to an array list
     */
    private Reservation(){
        tickets = new ArrayList<>();
    }

    /**
     * returns the airline
     * @return
     */
    public Airline getAirline() {
        return this.airline;
    }

    /**
     * returns the specific Airplane
     * @return
     */
    public Airplane getAirplane() {
        return this.airplane;
    }

    /**
     * returns the tickets that are in the array
     * @return
     */
    public List<Ticket> getTickets() {
        return this.tickets;
    }

    /**
     * Adds together ticket cost from tickets in the reservation
     * @return
     */
    public double getTotalCost() {
        return this.totalCost;
    }

    /**
     * returns the source Airport
     * @return
     */
    public String getSourceAirport() {
        return this.sourceAirport;
    }

    /**
     * returns the destination Airport
     * @return
     */
    public String getDestinationAirport() {
        return this.destinationAirport;
    }

    /**
     * returns the Date and Time of the booked flight
     * @return
     */
    public String getFlightDateTime() {
        return this.flightDateTime;
    }


    /**
     * NESTED Reservation BUILDER CLASS
     */
    public static class ReservationBuilder {
        private final Reservation reservation;

        /**
         *Constructor which builds a new Reservation Object
         */
        public ReservationBuilder() {
            this.reservation = new Reservation();
        }

        public ReservationBuilder setAirline(Airline airline){
            if (airline == null){
                throw new IllegalArgumentException("Bad Params, setAirline, ReservationBuilder");
            }
            reservation.airline = airline;
            return this;
        }


        public ReservationBuilder setAirplane(Airplane airplane) {
            if (airplane == null){
                throw new IllegalArgumentException("Bad Params, setAirplane, ReservationBuilder");
            }
            reservation.airplane = airplane;
            return this;
        }

        public ReservationBuilder addTicket(Ticket ticket) {
            if (ticket == null){
                throw new IllegalArgumentException("Bad Params, addTicket, ReservationBuilder");
            }
            reservation.tickets.add(ticket);
            reservation.totalCost += ticket.getCost();
            return this;
        }

        public ReservationBuilder setSourceAirport(String sourceAirport) {
            if (sourceAirport == null){
                throw new IllegalArgumentException("Bad Params, setSourceAirport, ReservationBuilder");
            }
            reservation.sourceAirport = sourceAirport;
            return this;
        }

        public ReservationBuilder setDestinationAirport(String destinationAirport) {
            if (destinationAirport == null){
                throw new IllegalArgumentException("Bad Params, setDestinationAirport, ReservationBuilder");
            }
            reservation.destinationAirport = destinationAirport;
            return this;
        }


        /**
         * Need To import Time class and implement it
         * @param flightDateTime
         * @return
         */
        public ReservationBuilder setFlightDateTime(String flightDateTime) {
            if (flightDateTime == null){
                throw new IllegalArgumentException("Bad Params, setFlightDateTime, ReservationBuilder");
            }
            reservation.flightDateTime = flightDateTime;
            return this;
        }

        public Reservation build() {
            return reservation;
        }
    }
}
