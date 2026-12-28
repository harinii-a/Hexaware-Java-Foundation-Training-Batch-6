package AssignmentDay15.Set1;

import java.time.LocalDate;

class Order {
    int id;
    double amount;
    String pincode;
    int stock;
    LocalDate couponExpiry;
    String paymentMode;

    Order(int id, double amount, String pincode, int stock, LocalDate couponExpiry, String paymentMode) {
        this.id = id;
        this.amount = amount;
        this.pincode = pincode;
        this.stock = stock;
        this.couponExpiry = couponExpiry;
        this.paymentMode = paymentMode;
    }

    public String toString() {
        return "Order " + id + " Amount: " + amount;
    }
}