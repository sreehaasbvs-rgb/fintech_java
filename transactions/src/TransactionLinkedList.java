public class TransactionLinkedList {

    TransactionNode head;

    public TransactionLinkedList() {
        this.head = null;
    }

    // Add transaction at the end
    public void add(Transaction data) {

        TransactionNode newNode = new TransactionNode(data);

        if (this.head == null) {
            this.head = newNode;
            return;
        }

        TransactionNode temp = this.head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Display completed transactions
    public void display() {

        if (this.head == null) {
            System.out.println("No completed transactions found.");
            return;
        }

        TransactionNode temp = this.head;

        while (temp != null) {

            System.out.println("Transaction ID: " + temp.data.transactionId);
            System.out.println("Type: " + temp.data.type);
            System.out.println("Amount: ₹" + temp.data.amount);
            System.out.println("Status: " + temp.data.status);
            System.out.println("-------------------------");

            temp = temp.next;
        }
    }

    // Delete transaction by ID
    public void deleteById(int transactionId) {

        if (this.head == null) {
            System.out.println("No transactions found.");
            return;
        }

        if (this.head.data.transactionId == transactionId) {

            this.head = this.head.next;

            System.out.println("Transaction deleted successfully.");
            return;
        }

        TransactionNode temp = this.head;

        while (temp.next != null) {

            if (temp.next.data.transactionId == transactionId) {

                temp.next = temp.next.next;

                System.out.println("Transaction deleted successfully.");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Transaction not found.");
    }

    // Linear search by transaction ID
    public void searchById(int transactionId) {

        if (this.head == null) {
            System.out.println("No transactions found.");
            return;
        }

        TransactionNode temp = this.head;

        while (temp != null) {

            if (temp.data.transactionId == transactionId) {

                System.out.println("Transaction found!");
                System.out.println("Transaction ID: " + temp.data.transactionId);
                System.out.println("Type: " + temp.data.type);
                System.out.println("Amount: ₹" + temp.data.amount);
                System.out.println("Status: " + temp.data.status);

                return;
            }

            temp = temp.next;
        }

        System.out.println("Transaction not found.");
    }
}