/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bankqueuesimulator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Customer {
    private String name;
    private int number;

    public Customer(String name, int number) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "Customer #" + number + ": " + name;
    }
}

public class BankQueueSimulator {
    private static Queue<Customer> queue = new LinkedList<>();
    private static int customerCounter = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bank Queue Menu ---");
            System.out.println("1. Add customer to queue");
            System.out.println("2. Serve next customer");
            System.out.println("3. View queue");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a number: ");
                scanner.next();
            }

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = scanner.nextLine();
                    Customer newCustomer = new Customer(name, customerCounter++);
                    queue.add(newCustomer);
                    System.out.println(newCustomer + " added to the queue.");
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("No customers in queue.");
                    } else {
                        Customer served = queue.poll();
                        System.out.println("Now serving: " + served);
                    }
                    break;

                case 3:
                    if (queue.isEmpty()) {
                        System.out.println("The queue is empty.");
                    } else {
                        System.out.println("Current Queue:");
                        for (Customer customer : queue) {
                            System.out.println(" - " + customer);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
