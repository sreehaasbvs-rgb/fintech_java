import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int min = 100001;
        int max = Integer.MAX_VALUE;

        Random rn = new Random();

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        Account account = new Account(accountId, customerName);

        int transactionId = rn.nextInt(min, max);

        while (true) {

            System.out.println("\n===== TRANSACTION MANAGEMENT =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Account");
            System.out.println("4. View Completed Transactions");
            System.out.println("5. Transaction Processing");
            System.out.println("6. Search Transaction");
            System.out.println("7. Delete Transaction");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter amount: ");
                    double depositAmount = sc.nextDouble();

                    account.deposit(
                            transactionId,
                            depositAmount
                    );

                    transactionId++;

                    break;

                case 2:

                    System.out.print("Enter amount: ");
                    double withdrawAmount = sc.nextDouble();

                    account.withdraw(
                            transactionId,
                            withdrawAmount
                    );

                    transactionId++;

                    break;

                case 3:

                    account.displayAccount();

                    break;

                case 4:

                    account.transactions.display();

                    break;

                case 5:

                    while (true) {

                        System.out.println("\n===== TRANSACTION PROCESSING =====");
                        System.out.println("1. Add Deposit");
                        System.out.println("2. Add Withdrawal");
                        System.out.println("3. Process Next Transaction");
                        System.out.println("4. View Pending Transactions");
                        System.out.println("5. Back");

                        System.out.print("Enter choice: ");
                        int processChoice = sc.nextInt();

                        switch (processChoice) {

                            case 1:

                                System.out.print("Enter deposit amount: ");
                                double amount = sc.nextDouble();

                                account.deposit(
                                        transactionId,
                                        amount
                                );

                                transactionId++;

                                break;

                            case 2:

                                System.out.print("Enter withdrawal amount: ");
                                double withdraw = sc.nextDouble();

                                account.withdraw(
                                        transactionId,
                                        withdraw
                                );

                                transactionId++;

                                break;

                            case 3:

                                account.processNextTransaction();

                                break;

                            case 4:

                                account.pendingTransactions.display();

                                break;

                            case 5:

                                break;

                            default:

                                System.out.println("Invalid choice.");
                        }

                        if (processChoice == 5) {
                            break;
                        }
                    }

                    break;

                case 6:

                    System.out.print("Enter Transaction ID: ");
                    int searchId = sc.nextInt();

                    account.transactions.searchById(searchId);

                    break;

                case 7:

                    System.out.print("Enter Transaction ID: ");
                    int deleteId = sc.nextInt();

                    account.transactions.deleteById(deleteId);

                    break;

                case 8:

                    System.out.println("To access new account Press 11");
                    System.out.println("To exit press 10");

                    int press = sc.nextInt();

                    if (press == 10) {

                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    } else if (press == 11) {

                        System.out.print("Enter new Account ID: ");
                        int newAccountId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String newCustomerName = sc.nextLine();

                        account = new Account(
                                newAccountId,
                                newCustomerName
                        );

                        transactionId = rn.nextInt(min, max);

                    } else {

                        System.out.println("Invalid option.");
                    }

                    break;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}