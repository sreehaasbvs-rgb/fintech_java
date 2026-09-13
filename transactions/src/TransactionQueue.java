public class TransactionQueue {

    TransactionNode front;
    TransactionNode rear;

    public TransactionQueue() {
        this.front = null;
        this.rear = null;
    }

    // Add transaction to queue
    public void enqueue(Transaction data) {

        TransactionNode newNode = new TransactionNode(data);

        if (this.front == null) {

            this.front = newNode;
            this.rear = newNode;

            return;
        }

        this.rear.next = newNode;
        this.rear = newNode;
    }

    // Remove and return the oldest transaction
    public Transaction dequeue() {

        if (this.front == null) {
            return null;
        }

        Transaction transaction = this.front.data;

        this.front = this.front.next;

        if (this.front == null) {
            this.rear = null;
        }

        return transaction;
    }

    // Display pending transactions
    public void display() {

        if (this.front == null) {
            System.out.println("No pending transactions.");
            return;
        }

        TransactionNode temp = this.front;

        while (temp != null) {

            System.out.println("Transaction ID: " + temp.data.transactionId);
            System.out.println("Type: " + temp.data.type);
            System.out.println("Amount: ₹" + temp.data.amount);
            System.out.println("Status: " + temp.data.status);
            System.out.println("-------------------------");

            temp = temp.next;
        }
    }
}