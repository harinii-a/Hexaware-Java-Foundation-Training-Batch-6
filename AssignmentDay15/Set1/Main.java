package AssignmentDay15.Set1;


import java.util.*;
import java.util.function.*;
import java.time.*;



public class Main {
    public static void main(String[] args) {

        //predicate rules
        Predicate<Order> amountRule = o -> o.amount > 0;
        Predicate<Order> pincodeRule = o -> o.pincode.matches("\\d{6}");
        Predicate<Order> stockRule = o -> o.stock > 0;
        Predicate<Order> couponRule = o -> !o.couponExpiry.isBefore(LocalDate.now());
        Predicate<Order> paymentRule = o -> o.paymentMode.equals("UPI") || o.paymentMode.equals("CARD");

        //combine predicates

        Predicate<Order> validOrder = amountRule
                .and(pincodeRule)
                .and(stockRule)
                .and(couponRule)
                .and(paymentRule);

        Predicate<Order> amountOrStock= amountRule.or(stockRule);
        Predicate<Order> invalidPayment= paymentRule.negate();

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(1, 1000, "612001", 5, LocalDate.now().plusDays(5), "UPI"));
        orders.add(new Order(2, 2000, "600001", 3, LocalDate.now().plusDays(2), "CARD"));
        orders.add(new Order(3, -500, "612001", 5, LocalDate.now().plusDays(5), "UPI"));
        orders.add(new Order(4, 1500, "123", 2, LocalDate.now().plusDays(3), "CARD"));

        System.out.println("VALID ORDERS");
        orders.stream().filter(validOrder).forEach(System.out::println);
        System.out.println("\nAMOUNT OR STOCK");
        orders.stream().filter(amountOrStock).forEach(System.out::println);
        System.out.println("\nINVALID PAYMENT");
        orders.stream().filter(invalidPayment).forEach(System.out::println);

        // function, bifunction
        double taxRate = 0.18;


        Function<Order, Double> getAmount = o -> o.amount;
        BiFunction<Double, Double, Double> calculateTax = (amount, rate) -> amount * rate;
        UnaryOperator<Double> payableAmount = amount -> amount + calculateTax.apply(amount, taxRate);

        Order o = orders.get(0);

        double amount = getAmount.apply(o);
        double tax = calculateTax.apply(amount, taxRate);
        double payable = payableAmount.apply(amount);

        System.out.println("\nAMOUNT: " + amount);
        System.out.println("TAX: " + tax);
        System.out.println("PAYABLE: " + payable);

        // optional

        System.out.println("\nOPTIONAL");

        System.out.println(findOrderById(orders, 1).map(x -> x.amount).orElse(0.0));
        System.out.println(findOrderById(orders, 11).orElse(new Order(0, 0, "", 0, LocalDate.now(), "")));

        Order found = findOrderById(orders, 2).orElseThrow(() -> new RuntimeException("Order not found"));

        System.out.println(found);

        //anonymous inner class and Lambda

        Predicate<Order> oldRule = new Predicate<Order>() {
            public boolean test(Order o) {
                return o.amount > 1000;
            }
        };

        Predicate<Order> newRule = o1 -> o1.amount > 1000;

        orders.stream().filter(oldRule).forEach(System.out::println);
        orders.stream().filter(newRule).forEach(System.out::println);

        double limit = 1000;

        Predicate<Order> capturedRule = order -> order.amount > limit;

        System.out.println("\nEFFECTIVELY FINAL");
        orders.stream().filter(capturedRule).forEach(System.out::println);
    }

    static Optional<Order> findOrderById(List<Order> orders, int id) {
        return orders.stream()
                .filter(o -> o.id == id)
                .findFirst();
    }
}
