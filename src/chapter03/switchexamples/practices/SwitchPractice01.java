package chapter03.switchexamples.practices;

public class SwitchPractice01 {
    public static void main(String[] args) {
        
        Object value = "Hello";
        
        switch(value) {
            case String s -> System.out.println(s);
            case Integer i -> System.out.println(i);
            default -> System.out.println("Other");
        }
    }
}
