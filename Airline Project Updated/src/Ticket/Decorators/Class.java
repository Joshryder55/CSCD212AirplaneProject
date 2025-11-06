package Ticket.Decorators;
import Ticket.TicketInterface.Ticket;

public class Class extends TicketDecorator{
    public int classType;

    public Class(String name, Ticket ticket, int classType){
        super(name, ticket);
        if (classType < 0){
            throw new IllegalArgumentException("Bad Params, Class Constructor");
        }
        this.classType = classType;
    }

    /**
     * Returns the description of the decorated Ticket object
     * @return
     */
    public String getDescription(){
        if (classType == 1){
            return this.ticket.getDescription() + "Class Type: First-Class --";
        }
        else if (classType == 2){
            return this.ticket.getDescription() + "Class Type: Business --";
        }
        else {
            return this.ticket.getDescription() + "Class Type: Economy --";
        }
    }

    /**
     * Adds the cost of the item to the existing cost and return total cost of the ticket object
     * @return
     */
    public double getCost(){
        if(classType == 1){
            return ticket.getCost() + 250.0;
        }
        else if(classType == 2){
            return ticket.getCost() + 100.0;
        }
        else {
            return ticket.getCost();
        }
    }
}
