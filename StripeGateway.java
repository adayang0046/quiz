
// Stripe Gateway
public class StripeGateway {
    public void makePayment(double paymentAmount, String cardholderName,
                            String cardNumber, String expirationDate) {
        System.out.println("\nStripe payment:");
        System.out.println("Amount: $" + paymentAmount);
        System.out.println("Cardholder: " + cardholderName);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Expiration: " + expirationDate);

    }
}
