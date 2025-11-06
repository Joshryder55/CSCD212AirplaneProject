package Ticket.Decorators;
import Ticket.TicketInterface.Ticket;

public class Seat extends TicketDecorator{
    private final String seatNumber;


    public Seat(String name, Ticket ticket, String seatNumber){
        super(name, ticket);
        if (seatNumber == null || seatNumber.isBlank()){
            throw new IllegalArgumentException("Bad Params, Seat Constructor");
        }
        this.seatNumber = seatNumber;
    }


    /**
     * Returns the description of the decorated Ticket object
     * @return
     */
    public String getDescription(){
        return this.ticket.getDescription() + " Seat: " + this.seatNumber + "\n";
    }


    /**
     * Adds the cost of the item to the existing cost and return total cost of the ticket object
     * @return
     */
    public double getCost(){
        return ticket.getCost();
    }
}
