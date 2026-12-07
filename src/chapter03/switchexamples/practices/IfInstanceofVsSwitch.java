package chapter03.switchexamples.practices;

/*
 * OLD WAY vs NEW WAY
 *
 * Both methods below give exactly the same results.
 *
 * Old way: a chain of if / else-if with instanceof.
 * New way: one switch with type patterns, guards and case null.
 *
 * The switch version is shorter, easier to read, and the compiler
 * checks the case order for us (dominance) and that every value
 * is handled (exhaustiveness).
 */
public class IfInstanceofVsSwitch {

    // OLD WAY
    static String oldWay(Object obj) {
        if (obj == null) {
            return "null value";
        } else if (obj instanceof String s) {
            return "String of length " + s.length();
        } else if (obj instanceof Integer i && i > 0) {
            return "Positive Integer " + i;
        } else if (obj instanceof Integer i) {
            return "Non-positive Integer " + i;
        } else {
            return "Other type";
        }
    }

    // NEW WAY
    static String newWay(Object obj) {
        return switch (obj) {
            case null                 -> "null value";
            case String s             -> "String of length " + s.length();
            case Integer i when i > 0 -> "Positive Integer " + i;
            case Integer i            -> "Non-positive Integer " + i;
            default                   -> "Other type";
        };
    }

    public static void main(String[] args) {
        Object[] values = {"hello", 5, -3, null, 2.0};

        for (Object v : values) {
            System.out.println("old: " + oldWay(v) + "  |  new: " + newWay(v));
        }
    }
}
