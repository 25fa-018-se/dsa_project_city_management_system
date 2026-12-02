import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);

    private static ComplaintLinkedList allComplaints =
            new ComplaintLinkedList();
    private static ComplaintQueue incomingQueue =
            new ComplaintQueue();
    private static ComplaintHashTable complaintTable =
            new ComplaintHashTable();
    private static PriorityMaxHeap urgentHeap =
            new PriorityMaxHeap();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("================================");
        System.out.println("       WELCOME TO CITYCARE");
        System.out.println(" Citizen Infrastructure Reporting");
        System.out.println("================================");

        while (running) {
            showMenu();
            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {
                case 1:
                    submitComplaint();
                    break;
                case 2:
                    allComplaints.displayAll();
                    break;
                case 3:
                    searchComplaint();
                    break;
                case 4:
                    processNextComplaint();
                    break;
                case 5:
                    assignHighestPriority();
                    break;
                case 6:
                    displaySortedComplaints();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using CityCare.");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1-7.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Submit a complaint");
        System.out.println("2. View all complaints");
        System.out.println("3. Search complaint by ID");
        System.out.println("4. Process next complaint (Queue)");
        System.out.println("5. Assign most urgent complaint (Max Heap)");
        System.out.println("6. View complaints sorted by priority");
        System.out.println("7. Exit");
    }

    private static void submitComplaint() {
        System.out.println("\n--- Submit a Complaint ---");

        System.out.print("Problem type (Pothole, Manhole, Streetlight, Water leak, Garbage): ");
        String type = input.nextLine();

        System.out.print("Description: ");
        String description = input.nextLine();

        System.out.print("Location: ");
        String location = input.nextLine().trim();

        System.out.print("Photo file path (or type None): ");
        String photoPath = input.nextLine();

        int priority;
        do {
            System.out.print("Priority (1 = low, 5 = very urgent): ");
            priority = readInt();

            if (priority < 1 || priority > 5) {
                System.out.println("Enter a number from 1 to 5.");
            }
        } while (priority < 1 || priority > 5);

        Complaint complaint = new Complaint(
                type, description, location, photoPath, priority);

        // Store the same complaint in each structure for its specific job.
        allComplaints.add(complaint);
        incomingQueue.enqueue(complaint);
        complaintTable.insert(complaint);
        urgentHeap.insert(complaint);

        System.out.println("\nComplaint submitted successfully!");
        System.out.println("Your complaint ID is: " + complaint.getId());
    }

    private static void searchComplaint() {
        System.out.print("Enter complaint ID: ");
        int id = readInt();

        Complaint result = complaintTable.search(id);

        if (result == null) {
            System.out.println("No complaint found with that ID.");
        } else {
            System.out.println("\nComplaint found:");
            System.out.println(result);
        }
    }

    private static void processNextComplaint() {
        Complaint complaint = incomingQueue.dequeue();

        if (complaint == null) {
            System.out.println("There are no pending complaints in the queue.");
            return;
        }

        complaint.setStatus("Under Review");
        System.out.println("Oldest complaint moved to Under Review:");
        System.out.println(complaint);
    }

    private static void assignHighestPriority() {
        Complaint complaint = null;

        // Ignore heap entries already processed through the normal queue.
        while (!urgentHeap.isEmpty()) {
            Complaint candidate = urgentHeap.extractMax();

            if (candidate.getStatus().equals("Pending")) {
                complaint = candidate;
                break;
            }
        }

        if (complaint == null) {
            System.out.println("There are no pending complaints left to assign.");
            return;
        }

        incomingQueue.removeById(complaint.getId());
        complaint.setStatus("Assigned");

        System.out.println("Most urgent complaint has been assigned:");
        System.out.println(complaint);
    }

    private static void displaySortedComplaints() {
        if (allComplaints.getSize() == 0) {
            System.out.println("There are no complaints to sort.");
            return;
        }

        Complaint[] sorted = allComplaints.toArray();
        ComplaintSorter.sortByPriority(sorted);

        System.out.println("\n--- Complaints: Highest Priority First ---");
        for (int i = 0; i < sorted.length; i++) {
            System.out.println("--------------------------------");
            System.out.println(sorted[i]);
        }
    }

    // Keeps asking until the user enters a whole number.
    private static int readInt() {
        while (true) {
            try {
                int number = Integer.parseInt(input.nextLine());
                return number;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }
}
