package chapter03.switchexamples.practices;

/*
 * TYPE PATTERNS WITH ARRAYS
 *
 * Arrays are objects too, so we can match them with type patterns:
 *     case int[] numbers
 *     case String[] words
 *
 * Guards work here as well, e.g. to catch an empty array first.
 */
public class ArrayTypeChecker {

    static String inspect(Object obj) {
        return switch (obj) {
            case int[] numbers when numbers.length == 0 -> "Empty int array";
            case int[] numbers    -> "int array of length " + numbers.length + ", first element: " + numbers[0];
            case String[] words   -> "String array: " + String.join(", ", words);
            case double[] values  -> "double array with " + values.length + " values";
            default               -> "Not an array type this method knows: " + obj;
        };
    }

    public static void main(String[] args) {
        System.out.println(inspect(new int[0]));
        System.out.println(inspect(new int[]{5, 10, 15}));
        System.out.println(inspect(new String[]{"Java", "Switch", "Pattern"}));
        System.out.println(inspect(new double[]{1.5, 2.5}));
        System.out.println(inspect("plain text"));
    }
}
