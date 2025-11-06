package Airline;

import Airplane.Airplane;
import java.util.ArrayList;
import java.util.List;

/**
 * The parent class which holds the constructor and method getName()
 */
public abstract class Airline {
    protected String name;
    protected List<Airplane> fleet;

    /**
     * Constructor which builds the specific object according to params passed in
     * @param name
     */
    public Airline(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Airline name cannot be null or empty");
        }
        this.name = name;
        this.fleet = new ArrayList<>();
    }

    /**
     * This method returns the name of the Airline object
     * @return  name
     */
    public String getName() {
        return name;
    }
}
