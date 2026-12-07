package chapter03.switchexamples.practices;

/*
 * PATTERN MATCHING FOR SWITCH: TYPE PATTERNS
 *
 * A type pattern like "case String s" does two things at once:
 *   1. It checks whether the value is a String.
 *   2. If yes, it casts the value and stores it in the variable s.
 *
 * No manual cast like (String) value is needed.
 */
public class TypeOfObjectFinder {

    static String describe(Object value) {
        return switch (value) {
            case String s  -> "String with value: " + s;
            case Integer i -> "Integer with value: " + i;
            case Double d  -> "Double with value: " + d;
            case Boolean b -> "Boolean with value: " + b;

            // default is required here: an Object can be of endless types
            default        -> "Unknown type: " + value.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        Object[] values = {"Java", 21, 3.14, true, 'A'};

        for (Object v : values) {
            System.out.println(describe(v));
        }
    }
}
