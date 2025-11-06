package Ticket.Decorators;

import Ticket.TicketInterface.Ticket;

public abstract class TicketDecorator implements Ticket {
    protected Ticket ticket;
    protected String name;

    /**
     * Constructor of Ticket Decorator
     * @param name
     * @param ticket
     */
    public TicketDecorator(String name, Ticket ticket){
        if (name == null || name.isBlank() || ticket == null){
            throw new IllegalArgumentException("Bad Params, TicketDecorator Constructor");
        }
        this.name = name;
        this.ticket = ticket;
    }

    /**
     * Returns the description of the decorated Ticket object
     * @return
     */
    @Override
    public String getDescription(){
        return ticket.getDescription();
    }

    /**
     * Adds the cost of the item to the existing cost and return total cost of the ticket object
     * @return
     */
    @Override
    public double getCost(){
        return ticket.getCost();
    }


}
