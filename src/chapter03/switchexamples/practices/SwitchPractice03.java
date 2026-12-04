package chapter03.switchexamples.practices;

public class SwitchPractice03 {
    public static void main(String[] args) {
        
        getDay(1);
    }
    
    public static String getDay(int day){
        String result = switch (day) {
            case 1 -> {
                System.out.println("Processing...");
                yield "Monday";
            }
            
            case 2 -> "Tuesday";
            
            default -> "Invalid day";
        };
        
        System.out.println(result);
        
        System.out.println("Switch completed!");
        
        return result;
    }
}


