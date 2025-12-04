import java.util.List;
import java.util.ArrayList;

abstract class Shape {
    abstract double area();  // method abstrak, wajib di-override oleh subclass
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius; // rumus luas lingkaran
    }
}

class Rectangle extends Shape {
    double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height; // rumus luas persegi/persegi panjang
    }
}

public class Latihan2 {
    public static void main(String[] args) {

                List<Shape> shapes = new ArrayList<Shape>();
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(4, 6));
        shapes.add(new Circle(2));


        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.area();   // polymorphism: panggil area() sesuai objek asli
        }

        System.out.println("Total area: " + totalArea);
    }
}