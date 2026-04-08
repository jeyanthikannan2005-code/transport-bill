import java.util.Scanner;
public class MainClass {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Transport t = null; 

        int choice;

        do {
            System.out.println("\n---- TRANSPORT MANAGEMENT SYSTEM ----");
            System.out.println("1. City Bus Booking");
            System.out.println("2. Luxury Bus Booking");
            System.out.println("3. Calculate Fare");
            System.out.println("4. Display Ticket");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                case 2:
                    System.out.print("Enter Passenger ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Passenger Name: ");
                    String name = sc.nextLine();

                    System.out.println("\nSelect Route:");
                    System.out.println("1. Chennai -> Bangalore");
                    System.out.println("2. Chennai -> Coimbatore");
                    System.out.println("3. Chennai -> Madurai");
                    System.out.println("4. Chennai -> Trichy");
                    System.out.println("5. Chennai -> Salem");

                    int route = sc.nextInt();

                    String from = "Chennai";
                    String to = "";
                    double dist = 0;

                    switch (route) {
                        case 1: to = "Bangalore"; dist = 350; break;
                        case 2: to = "Coimbatore"; dist = 500; break;
                        case 3: to = "Madurai"; dist = 460; break;
                        case 4: to = "Trichy"; dist = 330; break;
                        case 5: to = "Salem"; dist = 340; break;
                        default:
                            System.out.println("Invalid Route!");
                            continue;
                    }
                    if (choice == 1)
                        t = new CityBus(id, name, from, to, dist);
                    else
                        t = new LuxuryBus(id, name, from, to, dist);

                    System.out.println("Ticket Booked Successfully");
                    break;

                case 3:
                    if (t != null)
                        t.calculateFare();
                    else
                        System.out.println("Please book ticket first!");
                    break;

                case 4:
                    if (t != null)
                        t.displayTicket();
                    else
                        System.out.println("No ticket found!");
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }
}
