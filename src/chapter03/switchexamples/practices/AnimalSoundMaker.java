package chapter03.switchexamples.practices;

/*
 * PATTERN MATCHING WITH A SEALED CLASS HIERARCHY (NOT RECORDS)
 *
 * Patterns work with normal classes too, not only records.
 * Animal is a sealed abstract class, and Dog, Cat and Bird are final.
 *
 * "case Dog d" works like instanceof + downcast in one step,
 * so we can call Dog-only methods such as fetch() right away.
 */
public class AnimalSoundMaker {
    
    static sealed abstract class Animal permits Dog, Cat, Bird {
        final String name;
        
        Animal(String name) {
            this.name = name;
        }
    }
    
    static final class Dog extends Animal {
        Dog(String name) {
            super(name);
        }
        
        String fetch() {
            return name + " fetches the ball";
        }
    }
    
    static final class Cat extends Animal {
        Cat(String name) {
            super(name);
        }
    }
    
    static final class Bird extends Animal {
        Bird(String name) {
            super(name);
        }
    }
    
    static String sound(Animal animal) {
        return switch (animal) {
            case Dog d -> d.name + " says Woof, then " + d.fetch();   // Dog-only method
            case Cat c -> c.name + " says Meow";
            case Bird b -> b.name + " says Tweet";
        };
    }
    
    public static void main(String[] args) {
        Animal[] animals = {new Dog("Bruno"), new Cat("Luna"), new Bird("Kiwi")};
        
        for (Animal a : animals) {
            System.out.println(sound(a));
        }
    }
}
