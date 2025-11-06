package Airplane;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class Airplane {
    protected String model;
    protected int rows;
    protected int seatsPerRow;
    private final List<String> seats = new ArrayList<>();

    /**
     * Airplane Constructor, passed in model, rows, and seatsPerRow making a Specific Airplane model
     * all params will vary based on Airplane type
     * @param model
     * @param rows
     * @param seatsPerRow
     */
    public Airplane(String model, int rows, int seatsPerRow) {
        if (model == null || model.isBlank() || rows <= 0 || seatsPerRow <= 0) {
            throw new IllegalArgumentException("Bad Params, Airplane Constructor");
        }
        this.model = model;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
    }

    public String getModel() {
        return this.model;
    }

    public int getRows(){
        return this.rows;
    }

    public int getSeatsPerRow(){
        return this.seatsPerRow;
    }

    public int getTotalSeats(){
        return this.rows * this.seatsPerRow;
    }

    public abstract String getSeatLayout();


    /**
     * This method will fill the seat array with all available seats, works
     * @param rows
     * @param seatsPerRow
     */
    public void prepSeats(int rows, int seatsPerRow){
        if (rows <= 0 || seatsPerRow <= 0) {
            throw new IllegalArgumentException("Bad Params, prepSeats, Airplane");
        }
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < seatsPerRow; j++){

                    seats.add("Row: " + (i + 1) + ", Seat: " + (j + 1));

            }
        }

    }

    /**
     * This method will assign the first available seat in the correct class(chosen by the user)
     * It will then remove the seat from the list and update the seat in the ticket
     * @param classType
     */

    public String bookSeat(String classType){
        if (classType == null || classType.isBlank()) {
            throw new IllegalArgumentException("Bad Params, bookSeat, Airplane");
        }
        int startRow = 0, endRow = 0;
        String seatIdentifier = null;
        /**
         * First Class: Rows 1 - 4 \n" +
         * Business Class: Rows 5 - 10 \n" +
         * Economy Class: Rows 11 - 28 \n" +
         * 6 Seats per row, 168 seats total"
         */
        switch(classType.toLowerCase()){
            case "first-class":
                startRow = 0;
                endRow = 4;
                break;
            case "business":
                startRow = 4;
                endRow = 10;
                break;
            case "economy":
                startRow = 10;
                endRow = seats.size() - 1;
                break;
        }
        for(int i = startRow; i < endRow; i++){
            for(int j = 0; j < seatsPerRow; j++){
                //Seats[i][j] == true
                seatIdentifier = "Row: " + (i + 1) + ", Seat: " + (j + 1);
                if(seats.contains(seatIdentifier)){
                    //If the seat exists we mark it as false AKA booking the seat
                    //Seats[i][j] = false;

                    //remove the seat from the list

                    seats.remove(seatIdentifier);
                    return seatIdentifier;

                }
            }
        }
      System.out.println("No available seats in " + classType + " class");
        return null;
    }



}
