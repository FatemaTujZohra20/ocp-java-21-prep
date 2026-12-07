package chapter03.switchexamples.practices;

/*
 * SEALED TYPES + GUARDS
 *
 * Vehicle is sealed, so the switch below only has to cover Car, Truck
 * and Motorbike. No default is needed.
 *
 * Guards ("when") let us charge different tolls for the same type:
 *   - a car with 4 or more passengers gets a carpool discount
 *   - a heavy truck pays more than a light one
 */
public class TollBoothCalculator {

    sealed interface Vehicle permits Car, Truck, Motorbike {}

    record Car(int passengers) implements Vehicle {}

    record Truck(double weightInTons) implements Vehicle {}

    record Motorbike() implements Vehicle {}

    static double toll(Vehicle vehicle) {
        return switch (vehicle) {
            case Car c when c.passengers() >= 4      -> 3.0;   // carpool discount
            case Car c                               -> 5.0;
            case Truck t when t.weightInTons() > 10  -> 20.0;  // heavy truck
            case Truck t                             -> 12.0;
            case Motorbike m                         -> 2.0;
        };
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Car(1),
                new Car(4),
                new Truck(8),
                new Truck(15),
                new Motorbike()
        };

        for (Vehicle v : vehicles) {
            System.out.println(v + " pays $" + toll(v));
        }
    }
}
