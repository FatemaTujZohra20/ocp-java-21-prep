package chapter03.switchexamples.practices;

public class SwitchPractice02 {
    public static void main(String[] args) {
        int number = 3;
        
        String result = switch (number){
            case 1 -> {
                System.out.println("Processing... One");
                yield "One";
            }
            
            case 2 -> {
                System.out.println("Processing... Two");
                yield "Two";
            }
            
            default -> "Other";
        };
        
        System.out.println(result);
    }
}
