package chapter03.switchexamples.practices;

/*
 * A REAL-LIFE STYLE EXAMPLE: PAYMENTS
 *
 * Each payment type is a record, and Payment is sealed.
 * Record patterns take each payment apart so we can use its fields
 * directly (number, email, amount) without calling getters.
 */
public class PaymentProcessor {

    sealed interface Payment permits CreditCard, PayPal, Cash {}

    record CreditCard(String cardNumber, double amount) implements Payment {}

    record PayPal(String email, double amount) implements Payment {}

    record Cash(double amount) implements Payment {}

    static String process(Payment payment) {
        return switch (payment) {
            case CreditCard(String number, double amount) when amount > 1000 ->
                    "Card payment of $" + amount + " needs manager approval";

            case CreditCard(String number, double amount) ->
                    "Charged $" + amount + " to card ending in " + number.substring(number.length() - 4);

            case PayPal(String email, double amount) ->
                    "Sent $" + amount + " via PayPal from " + email;

            case Cash(double amount) ->
                    "Received $" + amount + " in cash";
        };
    }

    public static void main(String[] args) {
        Payment[] payments = {
                new CreditCard("4111222233334444", 250.0),
                new CreditCard("5555666677778888", 1500.0),
                new PayPal("buyer@example.com", 80.0),
                new Cash(20.0)
        };

        for (Payment p : payments) {
            System.out.println(process(p));
        }
    }
}
