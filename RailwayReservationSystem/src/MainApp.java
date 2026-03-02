import java.util.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ReservationSystem system = new ReservationSystem(5);

        while (true) {

            System.out.println("\n=== Railway Reservation System ===");
            System.out.println("1. Book Seat");
            System.out.println("2. Cancel by Seat Number");
            System.out.println("3. Cancel by Contact");
            System.out.println("4. Show Confirmed List");
            System.out.println("5. Show Waiting List");
            System.out.println("6. Show Available Seats");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Contact: ");
                    String contact = sc.nextLine();

                    Passenger p = new Passenger(name, age, gender, contact);
                    Ticket t = system.bookSeat(p);

                    if (t.getStatus().equals("Confirmed")) {
                        System.out.println("Seat Booked! Seat No: " + t.getSeatNumber());
                    } else if (t.getStatus().equals("Waiting")) {
                        System.out.println("Added to Waiting List.");
                    } else {
                        System.out.println("Duplicate Booking Detected!");
                    }
                    break;

                case 2:
                    System.out.print("Enter seat number: ");
                    int seat = Integer.parseInt(sc.nextLine());
                    boolean resultSeat = system.cancelBySeat(seat);
                    System.out.println(resultSeat ? "Cancelled Successfully!" : "Seat Not Found!");
                    break;

                case 3:
                    System.out.print("Enter contact number: ");
                    String cancelContact = sc.nextLine();
                    boolean resultContact = system.cancelByContact(cancelContact);
                    System.out.println(resultContact ? "Cancelled Successfully!" : "Contact Not Found!");
                    break;

                case 4:
                    system.showConfirmed();
                    break;

                case 5:
                    system.showWaiting();
                    break;

                case 6:
                    System.out.println("Available Seats: " + system.getAvailableSeats());
                    break;

                case 7:
                    System.out.println("Exiting System...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}