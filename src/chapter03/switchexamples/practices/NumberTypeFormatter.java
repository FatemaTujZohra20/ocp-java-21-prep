package chapter03.switchexamples.practices;

/*
 * SWITCHING ON A SUPERTYPE: Number
 *
 * Integer, Long, Double, Float and Short all extend Number.
 * The switch picks the right format for each wrapper type.
 *
 * Number is NOT sealed (anyone can extend it), so the compiler cannot
 * know every possible subtype. That is why default is required here.
 */
public class NumberTypeFormatter {

    static String format(Number number) {
        return switch (number) {
            case Integer i when i >= 1_000_000 -> "Integer in millions: " + (i / 1_000_000) + "M";
            case Integer i -> "Integer: " + i;
            case Long l    -> "Long: " + l + "L";
            case Double d  -> String.format("Double (2 decimals): %.2f", d);
            case Float f   -> "Float: " + f + "f";
            default        -> "Other Number type: " + number.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        System.out.println(format(42));
        System.out.println(format(5_000_000));
        System.out.println(format(9_876_543_210L));
        System.out.println(format(3.14159));
        System.out.println(format(2.5f));
        System.out.println(format((short) 7));
    }
}
