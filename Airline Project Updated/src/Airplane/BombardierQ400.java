package Airplane;

/**
 * This class is a child class to the Airplane class
 */
public class BombardierQ400 extends Airplane {

    /**
     * The constructor will call super and pass in model name, rows, and seatsPerRow specific to this airplane
     */
    public BombardierQ400() {
        super("BombardierQ400", 22, 4);
    }

    /**
     * Method implemented from abstract class, displays the seats in each class and adds them all together
     * @return
     */
    @Override
    public String getSeatLayout() {
        return "First Class: Rows 1 - 3 \n" +
                "Business Class: Rows 4 - 8 \n" +
                "Economy Class: Rows 9 - 22 \n" +
                "4 Seats per Row, 88 Seats Total";
    }
}
