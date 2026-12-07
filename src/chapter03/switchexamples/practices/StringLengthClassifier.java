package chapter03.switchexamples.practices;

/*
 * GUARDS ON A STRING SWITCH
 *
 * The selector here is a String, so "case String s" matches EVERY
 * String. Because of that, the switch is already exhaustive and no
 * default is needed.
 *
 * The guarded cases above it handle the special situations first.
 */
public class StringLengthClassifier {

    static String classify(String text) {
        return switch (text) {
            case null                            -> "No text (null)";
            case String s when s.isBlank()       -> "Empty or only spaces";
            case String s when s.length() <= 5   -> "Short text: \"" + s + "\"";
            case String s when s.length() <= 15  -> "Medium text: \"" + s + "\"";
            case String s                        -> "Long text: \"" + s + "\"";
        };
    }

    public static void main(String[] args) {
        System.out.println(classify(null));
        System.out.println(classify("   "));
        System.out.println(classify("Java"));
        System.out.println(classify("Pattern match"));
        System.out.println(classify("Pattern matching for switch"));
    }
}
