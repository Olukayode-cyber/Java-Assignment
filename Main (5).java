// Parent class
class Animal {
    void eat() {
        System.out.println("Animals eat food");
    }
}

// Single Inheritance
class Lion extends Animal {
    void roar() {
        System.out.println("Lion roar");
    }
}

// Multilevel Inheritance
class Kitten extends Cat {
    void weep() {
        System.out.println("Kitten weeps");
    }
}

// Hierarchical Inheritance
class Cat extends Animal {
    void meow() {
        System.out.println("Cat meows");
    }
}

// Multiple Inheritance using Interfaces
interface Pet {
    void play();
}

class Duck extends Animal implements Pet {
    void fly() {
        System.out.println("Duck flies");
    }

    public void play() {
        System.out.println("Duck plays");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        System.out.println("=== Single Inheritance ===");
        Lion d = new Lion();
        d.eat();
        d.roar();

        System.out.println("\n=== Multilevel Inheritance ===");
        Kitten p = new Kitten();
        p.eat();
        p.meow();
        p.weep();

        System.out.println("\n=== Hierarchical Inheritance ===");
        Cat c = new Cat();
        c.eat();
        c.meow();

        System.out.println("\n=== Multiple Inheritance (Interface) ===");
        Duck b = new Duck();
        b.eat();
        b.fly();
        b.play();
    }
}