public class Transaction {

    int transactionId;
    String type;
    double amount;
    String status;

    public Transaction(int transactionId, String type, double amount, String status) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.status = status;
    }
}