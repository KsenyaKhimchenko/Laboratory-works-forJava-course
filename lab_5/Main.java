
package lab_5;

import java.io.Serializable;
import java.util.*;

interface Drawable {
    void draw();
}

abstract class Shape implements Drawable, Serializable {

    private static final long serialVersionUID = 1L;
    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString() {
        return "color=" + shapeColor +
                ", area=" + String.format("%.2f", calcArea());
    }
}

class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    public double calcArea() {
        return width * height;
    }

    public void draw() {
        System.out.println("Drawing Rectangle");
    }

    public String toString() {
        return "Rectangle: " + super.toString();
    }
}

class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    public double calcArea() {
        return base * height / 2;
    }

    public void draw() {
        System.out.println("Drawing Triangle");
    }

    public String toString() {
        return "Triangle: " + super.toString();
    }
}

class Circle extends Shape {

    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    public double calcArea() {
        return Math.PI * radius * radius;
    }

    public void draw() {
        System.out.println("Drawing Circle");
    }

    public String toString() {
        return "Circle: " + super.toString();
    }
}

class ShapeModel {

    private Shape[] shapes = {
        new Rectangle("Red", 4, 5),
        new Circle("Blue", 3),
        new Triangle("Green", 6, 4),
        new Rectangle("Yellow", 2, 8),
        new Circle("Red", 5),
        new Triangle("Blue", 5, 3),
        new Rectangle("Green", 7, 2),
        new Circle("Yellow", 2),
        new Triangle("Red", 8, 5),
        new Rectangle("Blue", 3, 6)
    };

    public Shape[] getShapes() {
        return shapes;
    }

    public void setShapes(Shape[] shapes) {
        this.shapes = shapes;
    }

    public double getTotalArea() {
        double sum = 0;

        for (Shape shape : shapes) {
            sum += shape.calcArea();
        }

        return sum;
    }

    public double getAreaByType(Class<? extends Shape> type) {
        double sum = 0;

        for (Shape shape : shapes) {
            if (type.isInstance(shape)) {
                sum += shape.calcArea();
            }
        }

        return sum;
    }

    public void sortByArea() {
        Arrays.sort(shapes,
                Comparator.comparingDouble(Shape::calcArea));
    }

    public void sortByColor() {
        Arrays.sort(shapes,
                Comparator.comparing(Shape::getShapeColor));
    }
}

class ShapeView {

    public void printShapes(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }

    public void printArea(String text, double area) {
        System.out.printf("%s: %.2f%n", text, area);
    }
}

class ShapeController {

    private final ShapeModel model;
    private final ShapeView view;

    public ShapeController(ShapeModel model, ShapeView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {

        System.out.println("\nInitial shapes:");
        view.printShapes(model.getShapes());

        view.printArea("Total area", model.getTotalArea());

        view.printArea("Rectangle area",
                model.getAreaByType(Rectangle.class));

        view.printArea("Triangle area",
                model.getAreaByType(Triangle.class));

        view.printArea("Circle area",
                model.getAreaByType(Circle.class));

        model.sortByArea();
        System.out.println("\nSorted by area:");
        view.printShapes(model.getShapes());

        model.sortByColor();
        System.out.println("\nSorted by color:");
        view.printShapes(model.getShapes());
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ShapeModel model = new ShapeModel();
        ShapeView view = new ShapeView();
        ShapeController controller =
                new ShapeController(model, view);

        while (true) {

            System.out.println("\n=== LAB 5: I/O STREAMS ===");
            System.out.println("1. Show shapes");
            System.out.println("2. Find line with maximum words");
            System.out.println("3. Save shapes");
            System.out.println("4. Load shapes");
            System.out.println("5. Encrypt file");
            System.out.println("6. Decrypt file");
            System.out.println("7. Count HTML tags");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        controller.run();
                        break;

                    case 2:
                        System.out.print("File path: ");
                        FileManager.findMaxWords(scanner.nextLine());
                        break;

                    case 3:
                        System.out.print("Save file path: ");
                        FileManager.saveShapes(
                                model.getShapes(),
                                scanner.nextLine());
                        System.out.println("Shapes saved!");
                        break;

                    case 4:
                        System.out.print("Load file path: ");
                        model.setShapes(
                                FileManager.loadShapes(
                                        scanner.nextLine()));
                        view.printShapes(model.getShapes());
                        break;

                    case 5:
                    case 6:

                        System.out.print("Input file: ");
                        String input = scanner.nextLine();

                        System.out.print("Output file: ");
                        String output = scanner.nextLine();

                        System.out.print("Key character: ");
                        String key = scanner.nextLine();

                        if (key.length() != 1) {
                            throw new IllegalArgumentException(
                                    "Enter exactly one character");
                        }

                        if (choice == 5) {
                            FileManager.encrypt(
                                    input, output, key.charAt(0));
                        } else {
                            FileManager.decrypt(
                                    input, output, key.charAt(0));
                        }

                        System.out.println("Done!");
                        break;

                    case 7:
                        System.out.print("URL: ");
                        FileManager.countTags(scanner.nextLine());
                        break;

                    case 0:
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
