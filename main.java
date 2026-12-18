import java.util.Scanner;

public class main {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            circularQUEUE queue = new circularQUEUE();

            int choice;

            do {

                System.out.println("\n==================================");
                System.out.println("     PRINT JOB MANAGEMENT SYSTEM");
                System.out.println("==================================");

                System.out.println("1: Add print job");
                System.out.println("2: Process print job");
                System.out.println("3: Display all jobs");
                System.out.println("4: Check queue size");
                System.out.println("5: Check if queue is empty");
                System.out.println("6: Expand capacity");
                System.out.println("7: Check if queue is full");
                System.out.println("8: Run required testing");
                System.out.println("0: Exit");

                System.out.println("==================================");

                System.out.print("Enter your choice: ");

                while (!input.hasNextInt()) {
                    System.out.println("Invalid choice!");
                    input.next();
                    System.out.print("Enter your choice: ");
                }

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    // Add print job
                    case 1:

                        System.out.println("\n--- ADD PRINT JOB ---");

                        System.out.print("Enter Job ID: ");
                        String id = input.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = input.nextLine();

                        System.out.print("Enter Document Name: ");
                        String document = input.nextLine();

                        System.out.print("Enter Number of Pages: ");

                        if (!input.hasNextInt()) {
                            System.out.println("Invalid page number!");
                            input.nextLine();
                            break;
                        }

                        int pages = input.nextInt();
                        input.nextLine();

                        job job = new job(
                                id, name, document, pages);

                        queue.enqueue(job);

                        break;

                    // Process print job
                    case 2:

                        System.out.println("\n--- PROCESS PRINT JOB ---");

                        job removed = queue.dequeue();

                        if (removed != null) {
                            System.out.println("Processed successfully:");
                            removed.displayJob();
                        }

                        break;

                    // Display all jobs
                    case 3:

                        queue.displayAll();

                        break;

                    // Check size
                    case 4:

                        System.out.println(
                                "Queue Size: " + queue.size());

                        break;

                    // Check empty
                    case 5:

                        System.out.println(
                                "Is Empty: " + queue.isEmpty());

                        break;

                    // Expand capacity
                    case 6:

                        queue.expandCapacity();

                        break;

                    // Check full
                    case 7:

                        System.out.println(
                                "Is Full: " + queue.isFull());

                        break;

                    // Required testing
                    case 8:

                        if (queue.size() != 0 || queue.capacity != 4) {
                            System.out.println(
                                    "Please restart program for testing.");
                            break;
                        }

                        System.out.println("\n===== REQUIRED TESTING =====");

                        // STEP 1
                        System.out.println("\nSTEP 1: Check new queue");

                        System.out.println("Size: " + queue.size());
                        System.out.println("Empty: " + queue.isEmpty());
                        System.out.println("Full: " + queue.isFull());

                        // STEP 2
                        System.out.println("\nSTEP 2: Enqueue J101-J104");

                        queue.enqueue(new job(
                                "J101", "Warsame", "Assignment.docx", 5));

                        queue.enqueue(new job(
                                "J102", "Ahmed", "Report.pdf", 3));

                        queue.enqueue(new job(
                                "J103", "Mustaqim", "Project.docx", 8));

                        queue.enqueue(new job(
                                "J104", "Ali", "Research.pdf", 6));

                        System.out.println("Size: " + queue.size());
                        System.out.println("Full: " + queue.isFull());

                        // STEP 3
                        System.out.println("\nSTEP 3: Dequeue twice");

                        System.out.println(
                                "Removed: " + queue.dequeue().jobID);

                        System.out.println(
                                "Removed: " + queue.dequeue().jobID);

                        System.out.println("Size: " + queue.size());

                        // STEP 4
                        System.out.println(
                                "\nSTEP 4: Enqueue J105 and J106");

                        queue.enqueue(new job(
                                "J105", "Hassan", "Notes.docx", 4));

                        queue.enqueue(new job(
                                "J106", "Fatima", "Slides.pptx", 10));

                        System.out.println("Size: " + queue.size());

                        queue.displayAll();

                        // STEP 5
                        System.out.println("\nSTEP 5: Enqueue J107");

                        queue.enqueue(new job(
                                "J107", "Khalid", "Final.pdf", 7));

                        System.out.println("Size: " + queue.size());
                        System.out.println(
                                "Capacity: " + queue.capacity);

                        queue.displayAll();

                        // STEP 6
                        System.out.println(
                                "\nSTEP 6: Display and dequeue all");

                        queue.displayAll();

                        while (!queue.isEmpty()) {

                            job p = queue.dequeue();

                            System.out.println(
                                    "Processed: " + p.jobID);
                        }

                        System.out.println("Size: " + queue.size());
                        System.out.println(
                                "Empty: " + queue.isEmpty());

                        // STEP 7
                        System.out.println(
                                "\nSTEP 7: Expand capacity separately");

                        queue.expandCapacity();

                        System.out.println(
                                "Capacity: " + queue.capacity);

                        System.out.println("Size: " + queue.size());

                        break;

                    // Exit
                    case 0:

                        System.out.println(
                                "Thank you for using Print Job Management System!");

                        break;

                    default:

                        System.out.println(
                                "Invalid choice! Please try again.");
                }

            } while (choice != 0);

            input.close();
        }
    }

