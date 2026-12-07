package chapter03.switchexamples.practices;

/*
 * PATTERN CASES WITH A BLOCK BODY AND yield
 *
 * When a case needs more than one statement, use { } after the arrow.
 * Inside the block, "yield" gives back the value of the switch
 * expression (like return, but only for the switch).
 *
 * Cases that need just one expression can still use the short form.
 */
public class InputProcessorWithYield {

    static String process(Object input) {
        return switch (input) {
            case Integer i -> {
                int doubled = i * 2;
                System.out.println("  (doubling " + i + ")");
                yield "Doubled number: " + doubled;
            }

            case String s -> {
                String upper = s.toUpperCase();
                System.out.println("  (converting \"" + s + "\" to upper case)");
                yield "Upper case: " + upper;
            }

            default -> "Cannot process: " + input;   // short form, no yield needed
        };
    }

    public static void main(String[] args) {
        System.out.println(process(21));
        System.out.println(process("java"));
        System.out.println(process(4.5));
    }
}
