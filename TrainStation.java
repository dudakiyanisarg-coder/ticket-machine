package assignment2_000960088;
/**
 * TrainStation class manages user interaction with two TicketMachine instances.
 * It allows users to select their routes,Add number or passenger ,
 * Add any payment and attempt to print Tickets
 * @author Nisarg Dudakiya
 */
import java.util.Scanner;

public class TrainStation {
    /**
     * Main method to Use any Ticket Machine at the Train Station
     * @param args unused
     */
    public static void main(String[] args) {
        //Scanner for user input
        Scanner sc= new Scanner(System.in);
        // Create two TicketMachine
        TicketMachine machine1=new TicketMachine();
        TicketMachine machine2=new TicketMachine();

        while(true) { //while user does not exit the loop runs
            //Display main menu
            System.out.print("1. Approach first machine.\n");
            System.out.print("2. Approach second machine.\n");
            System.out.print("3. Exit\n");
            int choice = sc.nextInt();//Tells what user chose

            if(choice==1){
                viewMachine(machine1,sc);//displays machine 1
            }
            else if(choice==2){
                viewMachine(machine2,sc);//displays machine 2
            }
            else if(choice==3){
                break;//exits code
            }
            else{
                System.out.println("Invalid Choice.Try again");// Handles invalid input and prompts the user to try again.

            }
        }
        sc.close();

    }
    /**
     * Views Machine Menus and Status according to the TicketMachine chosen
     *
     * @param machine The TicketMachine instance to interact with.
     * @param scanner Scanner object for user input.
     */
    private static void viewMachine(TicketMachine machine,Scanner scanner){
        boolean view=true;
        while(view){// While loop for continuous user interaction until they step back.

            // Display machine status
            System.out.println("\n--------------------------------------------------------------------");
            System.out.println("Selected Route: " + (machine.getRoute() ));
            System.out.println("Children: " + machine.getChildTickets() + " Adults: " + machine.getAdultTickets()+ "\tChild Fare:$2.50 \t Adult Fare:$5.00 ");
            System.out.println("Balance : $" + machine.getBalance());
            System.out.println("--------------------------------------------------------------------");

            // Display options
            System.out.println("1. Select Route 'Uptown'");
            System.out.println("2. Select Route 'Downtown'");
            System.out.println("3. Add Adult Ticket");
            System.out.println("4. Remove Adult Ticket");
            System.out.println("5. Add Child Ticket");
            System.out.println("6. Remove Child Ticket");
            System.out.println("7. Insert Quarter ($0.25)");
            System.out.println("8. Insert Loonie ($1.00)");
            System.out.println("9. Insert Toonie ($2.00)");
            System.out.println("10. Print Ticket");
            System.out.println("11. Step away from machine");
            System.out.print("Your Choice: ");
            int option= scanner.nextInt();//chooses an option from user
            switch (option) {
                case 1:
                    machine.setRoute(1);//sets Route to UpTown
                    break;
                case 2:
                    machine.setRoute(2);//sets Route to DownTown
                    break;
                case 3:
                    machine.setAdultTickets(1);//Adds One Adult Ticket
                    break;
                case 4:
                    machine.setAdultTickets(0);//Removes One Adult Ticket
                    break;
                case 5:
                    machine.setChildTickets(1);//Adds One child Ticket
                    break;
                case 6:
                    machine.setChildTickets(0);//Removes One child Ticket
                    break;
                case 7:
                    machine.insertMoney(0.25);//Adds $0.25 to balance
                    break;
                case 8:
                    machine.insertMoney(1.00);//Adds $1.00 to balance
                    break;
                case 9:
                    machine.insertMoney(2.00);//Adds $2.00 to balance
                    break;
                case 10:
                    machine.printTicket();//Prints ticket if conditions met
                    break;
                case 11:
                    view = false;//Goes back to the Train Station
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");// Handles invalid input and prompts the user to try again.

            }


        }
    }
}
