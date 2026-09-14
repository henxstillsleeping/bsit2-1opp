import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PaymentGateway gateway = new PaymentGateway();

        // Sample payments
        gateway.add(new GCashPayment(
                1001, "Ana", 1500.00, "0917-555-0134"));

        gateway.add(new MayaPayment(
                1002, "Jerome", 899.50, "jerome@liceo.edu.ph"));

        gateway.add(new CashPayment(
                1003, "Liza", 250.00));

        int choice;

        do {
            System.out.println();
            System.out.println("=================================");
            System.out.println("          LICEO PAY");
            System.out.println("=================================");
            System.out.println("1. Make Payment");
            System.out.println("2. Show All Receipts");
            System.out.println("3. Find Payment");
            System.out.println("4. Total Collected");
            System.out.println("5. Refund All Refundable");
            System.out.println("6. Show Service Fees");
            System.out.println("7. Exit");
            System.out.println("=================================");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Make Payment ---");
                    System.out.println("1. GCash");
                    System.out.println("2. Maya");
                    System.out.println("3. Cash");
                    System.out.print("Choose payment method: ");

                    int method = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter payer name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    if (method == 1) {

                        System.out.print("Enter mobile number: ");
                        String mobile = scanner.nextLine();

                        gateway.add(new GCashPayment(
                                id, name, amount, mobile));

                        System.out.println("\nPayment added successfully.");

                    } else if (method == 2) {

                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();

                        gateway.add(new MayaPayment(
                                id, name, amount, email));

                        System.out.println("\nPayment added successfully.");

                    } else if (method == 3) {

                        gateway.add(new CashPayment(
                                id, name, amount));

                        System.out.println("\nPayment added successfully.");

                    } else {
                        System.out.println("Invalid payment method.");
                    }

                    break;

                case 2:
                    System.out.println("\n--- All Receipts ---");
                    gateway.processAll();
                    break;

                case 3:
                    System.out.println("\n--- Find Payment ---");
                    System.out.print("Enter payment ID: ");

                    int searchId = scanner.nextInt();

                    Payment found = gateway.findById(searchId);

                    if (found != null) {
                        System.out.println("Payment found:");
                        found.printReceipt();
                    } else {
                        System.out.println("Payment not found.");
                    }

                    break;

                case 4:
                    System.out.println("\n--- Total Collected ---");
                    System.out.printf(
                            "Total collected: PHP %.2f%n",
                            gateway.totalCollected());
                    break;

                case 5:
                    System.out.println("\n--- Refunds ---");
                    System.out.println(
                            "Refunding every payment that can be refunded:");
                    gateway.refundAll();
                    break;

                case 6:
                    System.out.println("\n--- Service Fees ---");
                    System.out.println(
                            "Service fees (the two serviceFee methods):");
                    gateway.showServiceFees();
                    break;

                case 7:
                    System.out.println("\nThank you for using LICEO PAY!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 7);

        scanner.close();
    }
}
