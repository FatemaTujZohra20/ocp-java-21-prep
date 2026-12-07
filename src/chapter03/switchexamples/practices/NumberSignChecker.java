package chapter03.switchexamples.practices;

/*
 * Guard Clause (= when )
 * GUARDED PATTERNS WITH "when"
 *
 * "case Integer i when i > 0" matches only if BOTH are true:
 *   1. the value is an Integer, and
 *   2. the condition after "when" is true.
 *
 * Order matters: the guarded cases must come BEFORE the plain
 * "case Integer i". If the plain one came first, it would catch every
 * Integer and the compiler would report the guarded cases as unreachable.
 */
public class NumberSignChecker {

    static String sign(Object value) {
        return switch (value) {
            case Integer i when i > 0 -> i + " is positive";
            case Integer i when i < 0 -> i + " is negative";
            case Integer i            -> i + " is zero";   // only 0 is left here
            default                   -> value + " is not an Integer";
        };
    }

    public static void main(String[] args) {
        System.out.println(sign(10));
        System.out.println(sign(-5));
        System.out.println(sign(0));
        System.out.println(sign("ten"));
    }
}
