public class Account {

    int accountId;
    String customerName;
    double balance;

    TransactionLinkedList transactions;
    TransactionQueue pendingTransactions;

    public Account(int accountId, String customerName) {

        this.accountId = accountId;
        this.customerName = customerName;
        this.balance = 0;

        this.transactions = new TransactionLinkedList();
        this.pendingTransactions = new TransactionQueue();
    }

    // Create deposit request
    public void deposit(int transactionId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        Transaction transaction =
                new Transaction(
                        transactionId,
                        "DEPOSIT",
                        amount,
                        "PENDING"
                );

        pendingTransactions.enqueue(transaction);

        System.out.println("Deposit request added to processing queue.");
        System.out.println("Transaction ID: " + transactionId);
    }

    // Create withdrawal request
    public void withdraw(int transactionId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        Transaction transaction =
                new Transaction(
                        transactionId,
                        "WITHDRAW",
                        amount,
                        "PENDING"
                );

        pendingTransactions.enqueue(transaction);

        System.out.println("Withdrawal request added to processing queue.");
        System.out.println("Transaction ID: " + transactionId);
    }

    // Process oldest pending transaction
    public void processNextTransaction() {

        Transaction transaction = pendingTransactions.dequeue();

        if (transaction == null) {
            System.out.println("No pending transactions.");
            return;
        }

        if (transaction.type.equals("DEPOSIT")) {

            balance = balance + transaction.amount;

        } else if (transaction.type.equals("WITHDRAW")) {

            if (transaction.amount > balance) {

                System.out.println("Transaction failed: Insufficient balance.");
                return;
            }

            balance = balance - transaction.amount;
        }

        transaction.status = "COMPLETED";

        transactions.add(transaction);

        System.out.println("Transaction processed successfully.");
        System.out.println("Transaction ID: " + transaction.transactionId);
        System.out.println("Current Balance: ₹" + balance);
    }

    // Display account details
    public void displayAccount() {

        System.out.println("-------------------------");
        System.out.println("Account ID: " + accountId);
        System.out.println("Customer: " + customerName);
        System.out.println("Balance: ₹" + balance);
        System.out.println("-------------------------");
    }
}