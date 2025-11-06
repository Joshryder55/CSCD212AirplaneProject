package Flight;

/**
 * The flight class which handles methods such as fly, loadBaggage, and boardingProcess
 */
public class Flight {
    /**
     * Prints a string to notify the user the plane is taking off
     * @param destination
     * @return
     */
    public String fly(String destination){
        if (destination == null || destination.isEmpty()){
            throw new IllegalArgumentException("Bad Params, fly, Flight");
        }
        return "This is your captain speaking. uhh were about to take off from Spokane en route to " + destination + ".\n" +
                "We will be giving out complimentary drinks and snacks once we get to cruising altitude. \n" +
                "Kick back, relax, enjoy the flight, and thank you for choosing to fly with us today!";
     }

    /**
     * Calls groups to board the plane, the boarding class is based on the class the user picked to sit in
     */
    public void boardingProcess(){
        System.out.println("We are about to begin the boarding process, please refer to your ticket for \n" +
                "the group you will be boarding with. When your group is called make your way to the gate. \n");
            try{
                Thread.sleep(5000);
            }catch(InterruptedException e){
                System.out.println("Error occured while pausing");
                e.printStackTrace();
            }
        System.out.println("Group 1 is now boarding, please make your way to the gate.\n");
            try{
                Thread.sleep(3000);
            }catch(InterruptedException e){
                System.out.println("Error occured while pausing");
                e.printStackTrace();
            }
        System.out.println("Groups 1 & 2 are now boarding, please make your way to the gate.\n");
            try{
                Thread.sleep(3000);
            }catch(InterruptedException e){
                System.out.println("Error occured while pausing");
                e.printStackTrace();
        }
        System.out.println("All groups are now Boarding.\n");
            try{
                Thread.sleep(3000);
            }catch(InterruptedException e){
                System.out.println("Error occured while pausing");
                e.printStackTrace();
            }
    }


    /**
     * This method loads checked bags the user included in their ticket
     * @param checkedBags
     * @return
     */
    public String loadBaggage(int checkedBags){
        if (checkedBags < 0){
            throw new IllegalArgumentException("Bad Params, loadBaggage, Flight");
        }
        return "The " + checkedBags + " Checked Bags that have been paid for are loaded into the plane! \n";
    }

}
