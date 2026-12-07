package chapter03.switchexamples.practices;

/*
 * ENUMS AND PATTERN MATCHING
 *
 * 1) Switching on the enum itself:
 *    A switch EXPRESSION that lists every constant is exhaustive,
 *    so no default is needed.
 *
 * 2) Switching on an Object that may hold an enum (Java 21):
 *    - we can use a qualified constant as a label: case Signal.RED
 *    - we can use a type pattern: case Signal s
 */
public class TrafficSignalAction {

    enum Signal { RED, YELLOW, GREEN }

    // 1) Switch on the enum: all three constants covered -> no default
    static String action(Signal signal) {
        return switch (signal) {
            case RED    -> "Stop";
            case YELLOW -> "Slow down";
            case GREEN  -> "Go";
        };
    }

    // 2) Switch on Object: qualified enum constant + type pattern
    static String describe(Object obj) {
        return switch (obj) {
            case Signal.RED  -> "Red signal! Stop right now";
            case Signal s    -> "Signal " + s + ": " + action(s);
            case String text -> "Just text, not a signal: " + text;
            default          -> "Unknown value";
        };
    }

    public static void main(String[] args) {
        for (Signal s : Signal.values()) {
            System.out.println(s + " -> " + action(s));
        }

        System.out.println();

        System.out.println(describe(Signal.RED));
        System.out.println(describe(Signal.GREEN));
        System.out.println(describe("GREEN"));
        System.out.println(describe(99));
    }
}
