package Airplane;

/**
 * Child class to the Airplane Class
 */
public class Boeing737 extends Airplane {
    /**
     * Constructor will call super pass in model name, rows, and seats per row in the airplane.
     */
    public Boeing737() {
        super("Boeing 737", 28, 6);
    }

    /**
     * Method implemented from abstract class, displays the seats in each class and adds them all together
     * @return
     */
    public String getSeatLayout(){
        return "First Class: Rows 1 - 4 \n" +
                "Business Class: Rows 5 - 10 \n" +
                "Economy Class: Rows 11 - 28 \n" +
                "6 Seats per row, 168 seats total";
    }
}
