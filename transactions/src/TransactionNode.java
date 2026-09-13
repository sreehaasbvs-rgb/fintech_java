public class TransactionNode {

    Transaction data;
    TransactionNode next;

    public TransactionNode(Transaction data) {
        this.data = data;
        this.next = null;
    }
}