package chapter03.switchexamples.practices;

/*
 * CASE ORDER AND DOMINANCE
 *
 * Rule: a more specific case must come BEFORE a more general one.
 *
 *   - String is a CharSequence, so "case String" goes before
 *     "case CharSequence".
 *   - Integer is a Number, so "case Integer" goes before "case Number".
 *   - A guarded case goes before the unguarded case of the same type.
 *
 * If a general case comes first, it "dominates" the specific one
 * (the specific one can never be reached) and the code does not compile.
 *
 * Try it in a copy of this file:
 *
 *     case CharSequence cs -> ...
 *     case String s        -> ...   // ERROR: dominated by CharSequence
 *
 *     case Integer i                -> ...
 *     case Integer i when i > 100   -> ...   // ERROR: dominated by Integer
 */
public class CaseOrderRules {

    static String check(Object obj) {
        return switch (obj) {
            case String s               -> "String: " + s;
            case CharSequence cs        -> "Other CharSequence: " + cs;   // e.g. StringBuilder
            case Integer i when i > 100 -> "Big Integer: " + i;
            case Integer i              -> "Integer: " + i;
            case Number n               -> "Other Number: " + n;          // e.g. Double, Long
            default                     -> "Something else: " + obj;
        };
    }

    public static void main(String[] args) {
        System.out.println(check("Java"));
        System.out.println(check(new StringBuilder("Builder")));
        System.out.println(check(500));
        System.out.println(check(7));
        System.out.println(check(2.5));
        System.out.println(check('x'));
    }
}
