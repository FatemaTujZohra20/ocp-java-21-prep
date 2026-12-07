package chapter03.switchexamples.practices;

/*
 * HANDLING null IN A PATTERN SWITCH
 *
 * Before Java 21, switching on null always threw a NullPointerException.
 * Now we can write "case null" to handle it safely.
 *
 * IMPORTANT: default does NOT match null.
 * Only "case null" (or "case null, default") does.
 */
public class NullHandlingSwitch {

    static String check(Object value) {
        return switch (value) {
            case null     -> "Value is null";
            case String s -> "String: " + s;
            default       -> "Something else: " + value;
        };
    }

    // "case null" can be combined with default into one label
    static String checkCombined(Object value) {
        return switch (value) {
            case String s      -> "String: " + s;
            case null, default -> "Null or not a String";
        };
    }

    public static void main(String[] args) {
        System.out.println(check("Hello"));
        System.out.println(check(null));
        System.out.println(check(42));

        System.out.println(checkCombined("World"));
        System.out.println(checkCombined(null));
        System.out.println(checkCombined(3.5));

        // Without "case null", a null value throws NullPointerException
        try {
            Object nothing = null;
            switch (nothing) {
                case String s -> System.out.println(s);
                default       -> System.out.println("default");
            }
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: there was no case null to handle it");
        }
    }
}
