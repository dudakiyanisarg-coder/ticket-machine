package assignment2_000960088;
/**
 * Users can select a route, number of tickets, insert money, and print tickets.
 *
 * @author Nisarg Dudakiya
 */
public class TicketMachine {
    // Instance Variables
    private int route; // Selected route (1 or 2)
    private int childTickets; // Number of child tickets selected
    private int adultTickets; // Number of adult tickets selected
    private double balance; // Money inserted into the machine
    private final double childFare= 2.50; // Cost of one child ticket
    private final double adultFare=5.00; // Cost of one adult ticket

    /**
     * Constructs a Ticket machine resetting variables to start with
     */
    public TicketMachine(){
        this.route = 0; // No route selected initially
        this.childTickets = 0;
        this.adultTickets = 0;
        this.balance = 0.0;

    }
    /**
     * Sets the selected route.
     *
     * @param route Route number (1 or 2)
     */
    public void setRoute(int route) {
        this.route = route;//updates route selected
    }
    /**
     * Gets the selected route.
     *
     * @return The selected route
     */
    public String getRoute() {
        switch (this.route){//Displays selected Route
            case 0://Start of program
                return "No Route is Selected";
            case 1://Uptown
                return "Route Selected is Uptown";
            case 2://Downtown
                return "Route Selected is Downtown";
            default://Error Handling
                return "Invalid";

        }
    }

    /**
     * Increases or Decreases number of child Ticket by one
     * @param number
     */
    public void setChildTickets(int number) {
        switch(number){//Adds or Removes Child Tickets
            case 0://Removes Child Ticket
                childTickets--;
                break;
            case 1://Adds Child Ticket
                childTickets++;
                break;
        }
    }
    /**
     * Increases or Decreases number of Adult Ticket by one
     * @param number
     */
    public void setAdultTickets(int number) {
        switch(number){//Adds or Removes Adult Tickets
            case 0://Removes Adult Ticket
                adultTickets--;
                break;
            case 1://Adds Adult Ticket
                adultTickets++;
                break;
        }
    }
    /**
     * Gets the number of child tickets selected.
     *
     * @return Number of child tickets
     */
    public int getChildTickets() {
        return childTickets;
    }
    /**
     * Gets the number of adult tickets selected.
     *
     * @return Number of adult tickets
     */
    public int getAdultTickets() {
        return adultTickets;
    }

    /**
     * Inserts money into the machine.
     *
     * @param amount The amount to insert (0.25, 1.0, 2.0 allowed)
     */
    public void insertMoney(double amount) {
            balance += amount;
    }
    /**
     * Gets the owing balance to pay
     *
     * @return The balance to pay
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Attempts to print a ticket if conditions are met
     * @return
     */
    public void printTicket(){
        double totalCost = (childTickets * childFare) + (adultTickets * adultFare);
        if (route != 0 && totalCost > 0 && balance >= totalCost) {//prints if all conditions met
            resetMachine();
            System.out.println("Ticket Printed!");
        }
        else {//Not all conditions met
            System.out.println("Cannot print ticket.");

        }
    }
    /**
     * Resets the machine for the next customer.
     */
    public void resetMachine() {
        route = 0;
        childTickets = 0;
        adultTickets = 0;
        balance = 0.0;
    }
    /**
     * The method provides a string of the TicketMachine object.
     * @return A string describing TicketMachine.
     */
    public String toString() {
        return "TicketMachine{" +
                "route=" + getRoute() + // Get the readable string for the route
                ", childTickets=" + childTickets +
                ", adultTickets=" + adultTickets +
                ", balance=$" + balance + // Format the balance to two decimal places
                '}';
    }

    /**
     * The start of program
     * @param args
     */
    public static void main(String[] args) {

    }
}
