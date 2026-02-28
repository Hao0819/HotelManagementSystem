public class Payment {
    private String paymentId;
    private String bookingId;
    private String guestId;
    private double amount;
    private String paymentMethod;
    private String transactionStatus;

    public Payment(String paymentId, String bookingId, String guestId, double amount, String paymentMethod, String transactionStatus){
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionStatus = transactionStatus;
    }

    public String getPaymentId(){
        return paymentId;
    }

    public String getBookingID(){
        return bookingId;
    }

    public String getGuestId(){
        return guestId;
    }

    public double getAmount(){
        return amount;
    }

    public String getPaymentMethod(){
        return paymentMethod;
    }

    public String getTransactionStatus(){
        return transactionStatus;
    }

    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    @Override
    public String toString(){
        return String.format("%-10s %-11s %-10s %-8s %-12s %-10s" ,
                paymentId, guestId, bookingId, amount, paymentMethod, transactionStatus);
    }
}
