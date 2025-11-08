

public class Main {
    public static void main(String[] args) {
        // PayPal simple test
        PayPalGateway payPalGateway = new PayPalGateway();
        PaymentProcessor paypalProcessor =
                new PayPalAdapter(payPalGateway, "ada0000@gmail.com");
        paypalProcessor.processPayment(5.55);

        // Stripe simple test
        StripeGateway stripeGateway = new StripeGateway();
        PaymentProcessor stripeProcessor =
                new StripeAdapter(stripeGateway, "Ada Yang", "123456789", "12/26");
        stripeProcessor.processPayment(20.67);

        // Square simple test
        SquareGateway squareGateway = new SquareGateway();
        PaymentProcessor squareProcessor =
                new SquareAdapter(squareGateway, "CA1001");
        squareProcessor.processPayment(68.68); 
    }
}
