import java.util.List;
import java.util.ArrayList;

class Animal {
    void speak() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void speak() {
        System.out.println("Dog: Woof!");
    }

    void fetch() {
        System.out.println("Dog is fetching a stick!");
    }
}

class Bird extends Animal {
    @Override
    void speak() {
        System.out.println("Bird: Tweet!");
    }
}

public class Latihan1 {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();

        animals.add(new Dog());
        animals.add(new Bird());
        animals.add(new Dog());

        for (Animal a : animals) {
            a.speak();

            if (a instanceof Dog) {
                ((Dog) a).fetch();
            }
        }
    }
}
