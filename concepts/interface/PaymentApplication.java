// -------- Payment Interface (Contract) --------
interface PaymentProcessor {
    void pay(double amount);
}


// -------- UPI Implementation --------
class UpiPayment implements PaymentProcessor {

    @Override
    public void pay(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount);
        // call UPI gateway
        // validate UPI ID
        // handle success/failure
    }
}


// -------- Credit Card Implementation --------
class CreditCardPayment implements PaymentProcessor {

    @Override
    public void pay(double amount) {
        System.out.println("Processing Credit Card payment of ₹" + amount);
        // validate card details
        // call card payment gateway
        // handle response
    }
}


// -------- Business Object --------
class Order {
    private double amount;
    private boolean isPaid;

    Order(double amount) {
        this.amount = amount;
        this.isPaid = false;
    }

    double getAmount() {
        return amount;
    }

    void markAsPaid() {
        this.isPaid = true;
        System.out.println("Order marked as PAID");
    }
}


// -------- Business Logic (THIS DOES NOT CHANGE) --------
class PaymentService {

    void processOrder(Order order, PaymentProcessor paymentProcessor) {

        // 1. Validate order
        if (order.getAmount() <= 0) {
            throw new IllegalArgumentException("Invalid order amount");
        }

        // 2. Apply discount (business rule)
        double finalAmount = applyDiscount(order.getAmount());

        // 3. Take payment (interface call)
        paymentProcessor.pay(finalAmount);

        // 4. Update order status
        order.markAsPaid();

        // 5. Send confirmation
        sendConfirmation();
    }

    private double applyDiscount(double amount) {
        return amount * 0.9; // 10% discount
    }

    private void sendConfirmation() {
        System.out.println("Payment confirmation sent to user");
    }
}


// -------- Application Entry Point --------
public class PaymentApplication {

    public static void main(String[] args) {

        Order order = new Order(1000);
        PaymentService paymentService = new PaymentService();

        // Choose payment method (edge of system)
        PaymentProcessor paymentProcessor;

        String userChoice = "UPI"; // or "CARD"

        if (userChoice.equals("UPI")) {
            paymentProcessor = new UpiPayment();
        } else {
            paymentProcessor = new CreditCardPayment();
        }

        // Business logic remains the same
        paymentService.processOrder(order, paymentProcessor);
    }
}
