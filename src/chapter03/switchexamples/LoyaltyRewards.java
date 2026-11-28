package chapter03.switchexamples;

/**
 * Example : loyalty rewards (fall-through on purpose)
 * <p>
 * New idea: leaving out break deliberately,
 * so a higher level also gets the rewards of the levels below it.
 * <p>
 * Level 3 enters at case 3, then keeps running down through case 2 and case 1 until it meets break.
 * Level 2 enters lower down, so it skips the cake.
 * This is the same fall-through the exam uses as a trap, here used as a feature.
 * Trace it the same way: find the entry point, run downwards, stop at break.
 */

public class LoyaltyRewards {
    
    static void printRewards(int level){
        
        System.out.println("Level " + level + " rewards:");
        
        switch(level){
            case 3:
                System.out.println("  - Free cake every Friday");
                // no break: level 3 also gets everything below
            case 2:
                System.out.println("  - 10% discount");
                // no break: level 2 also gets level 1's reward
            case 1:
                System.out.println(" - Free coffee on your birthday");
                break;
            default:
                System.out.println("  - No rewards yet, Join the club!");
        }
    }
    
    
    public static void main(String[] args){
        printRewards(3);
        printRewards(2);
        printRewards(1);
        printRewards(0);
    }
}
