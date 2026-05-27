public class Booking {

    int bookingID,customerID,amount,pickupTime,dropTime;

    char from, to;

    public Booking(int bookingID, int customerID, char from, char to, int pickupTime, int dropTime, int amount) {
        this.bookingID = bookingID;
        this.customerID = customerID;
        this.amount = amount;
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.from = from;
        this.to = to;
    }
}
