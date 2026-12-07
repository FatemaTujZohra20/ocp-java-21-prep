package chapter03.switchexamples.practices;

import java.util.List;
import java.util.Map;
import java.util.Set;

/*
 * TYPE PATTERNS WITH COLLECTIONS
 *
 * Generic type information (like List<String>) is erased at runtime.
 * So when switching on an Object, use the wildcard form:
 *     case List<?> list      // OK
 *     case List<String> list // compile error from Object: not safe to check
 */
public class CollectionTypeChecker {

    static String inspect(Object obj) {
        return switch (obj) {
            case List<?> list when list.isEmpty() -> "Empty list";
            case List<?> list   -> "List with " + list.size() + " items, first one: " + list.get(0);
            case Set<?> set     -> "Set with " + set.size() + " unique items";
            case Map<?, ?> map  -> "Map with keys: " + map.keySet();
            default             -> "Not a collection: " + obj;
        };
    }

    public static void main(String[] args) {
        System.out.println(inspect(List.of()));
        System.out.println(inspect(List.of("apple", "banana", "cherry")));
        System.out.println(inspect(Set.of(1, 2, 3)));
        System.out.println(inspect(Map.of("Java", 21)));
        System.out.println(inspect("text"));
    }
}
