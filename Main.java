import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueManager manager = new QueueManager(5); // 5 minutes avg service time per person

        System.out.println("===== Digital Queue Organizer =====");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Add person to queue");
            System.out.println("2. Serve next person");
            System.out.println("3. View current queue");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Is this a priority case? (y/n): ");
                    boolean isPriority = sc.nextLine().trim().equalsIgnoreCase("y");

                    Ticket ticket = manager.addPerson(name, isPriority);
                    int wait = manager.getEstimatedWaitMinutes(ticket);
                    System.out.println("Added: " + ticket);
                    System.out.println("Estimated wait time: " + wait + " minutes");
                    break;

                case 2:
                    Ticket served = manager.serveNext();
                    if (served == null) {
                        System.out.println("Queue is empty. No one to serve.");
                    } else {
                        System.out.println("Now serving: " + served);
                    }
                    break;

                case 3:
                    manager.displayQueue();
                    System.out.println("Total people waiting: " + manager.totalWaiting());
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting Digital Queue Organizer. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        sc.close();
    }
}
