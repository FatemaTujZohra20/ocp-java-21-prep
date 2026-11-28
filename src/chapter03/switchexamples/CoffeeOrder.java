package chapter03.switchexamples;

public class CoffeeOrder {
    
    enum Size{
        SMALL,
        MEDIUM,
        LARGE
    }
    
    static void prepare(Size size){
        final int BASE_SHOTS = 1;
        // a constant used inside the branches
        
        switch(size){
            case SMALL -> System.out.println("Small: " + BASE_SHOTS + " shot");
            case MEDIUM -> {
                int shots = BASE_SHOTS + 1;
                System.out.println("Medium: " + shots + " shots");
            }
            case Size.LARGE -> {         // Java 21: Type.VALUE is allowed
                int shots = BASE_SHOTS + 2;
                System.out.println("Large: " + shots + " shots" );
                System.out.println(" (extra cup sleeve added)");
            }
        }
    }
    
    public static void main(String[] args) {
        prepare(Size.SMALL);
        prepare(Size.MEDIUM);
        prepare(Size.LARGE);
    }
}
