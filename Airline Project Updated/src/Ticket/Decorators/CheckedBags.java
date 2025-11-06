package Ticket.Decorators;
import Ticket.TicketInterface.Ticket;

public class CheckedBags extends TicketDecorator{
    public int checkedBags;

    /**
     * Constructor which calls super on name and ticket and sets checked Bags
     * @param name
     * @param ticket
     * @param checkedBags
     */
    public CheckedBags(String name, Ticket ticket, int checkedBags){
        super(name, ticket);
        if (checkedBags < 0){
            throw new IllegalArgumentException("Bad Params, CheckedBags Constructor");
        }
        this.checkedBags = checkedBags;
    }

    /**
     * Returns the description of the decorated Ticket object
     * @return
     */
    public String getDescription(){
        return this.ticket.getDescription() + this.checkedBags + " Checked Bags \n";
    }

    /**
     * Adds the cost of the item to the existing cost and return total cost of the ticket object
     * @return
     */
    public double getCost(){
        return this.ticket.getCost() + (this.checkedBags * 25);
    }
}


