package Ticket.TicketInterface;


public class BasicTicket implements Ticket {

    @Override
    public String getDescription(){
        return "";
    }

    @Override
    public double getCost(){
        return 100;
    }


}
