package chapter03.switchexamples.practices;

/*
 * RECORD PATTERNS + GUARDS ON DIFFERENT NOTIFICATION TYPES
 *
 * Each notification type has different fields. Record patterns let us
 * pull out exactly the fields we need, and guards handle special cases:
 *   - an urgent email gets a special label
 *   - a long SMS is shortened to 20 characters
 */
public class NotificationSender {

    sealed interface Notification permits Email, Sms, Push {}

    record Email(String to, String subject, boolean urgent) implements Notification {}

    record Sms(String phone, String text) implements Notification {}

    record Push(String appName, String message) implements Notification {}

    static String send(Notification notification) {
        return switch (notification) {
            case Email(String to, String subject, boolean urgent) when urgent ->
                    "URGENT email to " + to + ": " + subject;

            case Email(String to, String subject, boolean urgent) ->
                    "Email to " + to + ": " + subject;

            case Sms(String phone, String text) when text.length() > 20 ->
                    "SMS to " + phone + " (shortened): " + text.substring(0, 20) + "...";

            case Sms(String phone, String text) ->
                    "SMS to " + phone + ": " + text;

            case Push(String appName, String message) ->
                    "[" + appName + "] " + message;
        };
    }

    public static void main(String[] args) {
        Notification[] notifications = {
                new Email("team@example.com", "Server is down", true),
                new Email("friend@example.com", "Lunch tomorrow?", false),
                new Sms("555-0101", "Your code is 4821"),
                new Sms("555-0102", "Your parcel will arrive between 2 PM and 5 PM today"),
                new Push("StudyApp", "Time for your Java practice!")
        };

        for (Notification n : notifications) {
            System.out.println(send(n));
        }
    }
}
