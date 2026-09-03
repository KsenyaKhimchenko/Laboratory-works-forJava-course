package lab_3;
import java.util.Arrays;
import java.util.Comparator;

// Інтерфейс Drawable
interface Drawable {
    void draw();
}

// Абстрактний клас Shape
abstract class Shape implements Drawable {

    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    // Абстрактний метод обчислення площі
    public abstract double calcArea();

    @Override
    public String toString() {
        return "color=" + shapeColor +
                ", area=" + String.format("%.2f", calcArea());
    }
}


// Клас Rectangle
class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }

    @Override
    public String toString() {
        return "Rectangle: " + super.toString() +
                ", width=" + width +
                ", height=" + height;
    }
}


// Клас Triangle
class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return base * height / 2;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Triangle");
    }

    @Override
    public String toString() {
        return "Triangle: " + super.toString() +
                ", base=" + base +
                ", height=" + height;
    }
}


// Клас Circle
class Circle extends Shape {

    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }

    @Override
    public String toString() {
        return "Circle: " + super.toString() +
                ", radius=" + radius;
    }
}


// MODEL
class ShapeModel {

    private Shape[] shapes;

    public ShapeModel() {

        shapes = new Shape[]{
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
    }

    public Shape[] getShapes() {
        return shapes;
    }

    // Сумарна площа всіх фігур
    public double getTotalArea() {

        double sum = 0;

        for (Shape shape : shapes) {
            sum += shape.calcArea();
        }

        return sum;
    }

    // Сумарна площа фігур певного виду
    public double getAreaByType(Class<? extends Shape> type) {

        double sum = 0;

        for (Shape shape : shapes) {

            if (type.isInstance(shape)) {
                sum += shape.calcArea();
            }
        }

        return sum;
    }

    // Сортування за площею
    public void sortByArea() {

        Arrays.sort(
                shapes,
                Comparator.comparingDouble(Shape::calcArea)
        );
    }

    // Сортування за кольором
    public void sortByColor() {

        Arrays.sort(
                shapes,
                Comparator.comparing(Shape::getShapeColor)
        );
    }
}


// VIEW
class ShapeView {

    // Виведення масиву фігур
    public void printShapes(Shape[] shapes) {

        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }

    // Виведення площі
    public void printArea(String text, double area) {

        System.out.printf(
                "%s: %.2f%n",
                text,
                area
        );
    }

    public void printTitle(String title) {

        System.out.println(
                "\n--- " + title + " ---"
        );
    }
}


// CONTROLLER
class ShapeController {

    private final ShapeModel model;
    private final ShapeView view;

    public ShapeController(ShapeModel model, ShapeView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {

        // Початковий масив
        view.printTitle("Initial shapes");

        view.printShapes(
                model.getShapes()
        );


        // Загальна площа
        view.printArea(
                "Total area",
                model.getTotalArea()
        );


        // Площа прямокутників
        view.printArea(
                "Total Rectangle area",
                model.getAreaByType(Rectangle.class)
        );


        // Площа трикутників
        view.printArea(
                "Total Triangle area",
                model.getAreaByType(Triangle.class)
        );


        // Площа кіл
        view.printArea(
                "Total Circle area",
                model.getAreaByType(Circle.class)
        );


        // Сортування за площею
        model.sortByArea();

        view.printTitle("Sorted by area");

        view.printShapes(
                model.getShapes()
        );


        // Сортування за кольором
        model.sortByColor();

        view.printTitle("Sorted by color");

        view.printShapes(
                model.getShapes()
        );
    }
}


// Головний клас програми
public class Main {

    public static void main(String[] args) {

        ShapeModel model = new ShapeModel();

        ShapeView view = new ShapeView();

        ShapeController controller =
                new ShapeController(model, view);

        controller.run();
    }
}