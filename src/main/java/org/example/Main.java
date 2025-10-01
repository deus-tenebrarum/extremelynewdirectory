package org.example;

public class Main {
    public static void main(String[] args) {
        // Создание объектов Circle
        Circle circle1 = new Circle();
        Circle circle2 = new Circle(5.0);
        Circle circle3 = new Circle(3.5, "red", false);

        // Создание объектов Rectangle
        Rectangle rectangle1 = new Rectangle();
        Rectangle rectangle2 = new Rectangle(4.0, 6.0);
        Rectangle rectangle3 = new Rectangle(2.5, 3.5, "blue", true);

        // Создание объектов Triangle
        Triangle triangle1 = new Triangle();
        Triangle triangle2 = new Triangle(3.0, 4.0, 5.0);
        Triangle triangle3 = new Triangle(5.0, 5.0, 8.0, "orange", true);
        Triangle triangle4 = new Triangle(2.0, 2.0, 2.0, "pink", false);

        // Вывод информации о кругах
        System.out.println("=== КРУГИ ===");
        printCircleInfo(circle1, "Круг 1");
        printCircleInfo(circle2, "Круг 2");
        printCircleInfo(circle3, "Круг 3");

        // Вывод информации о прямоугольниках
        System.out.println("=== ПРЯМОУГОЛЬНИКИ ===");
        printRectangleInfo(rectangle1, "Прямоугольник 1");
        printRectangleInfo(rectangle2, "Прямоугольник 2");
        printRectangleInfo(rectangle3, "Прямоугольник 3");

        // Вывод информации о треугольниках
        System.out.println("=== ТРЕУГОЛЬНИКИ ===");
        printTriangleInfo(triangle1, "Треугольник 1");
        printTriangleInfo(triangle2, "Треугольник 2");
        printTriangleInfo(triangle3, "Треугольник 3");
        printTriangleInfo(triangle4, "Треугольник 4");

        // Демонстрация работы методов
        System.out.println("=== ДЕМОНСТРАЦИЯ ИЗМЕНЕНИЙ ===");

        // Изменение свойств circle1
        circle1.setColor("yellow");
        circle1.setFilled(false);
        circle1.setRadius(2.0);
        System.out.println("Измененный круг 1: " + circle1);
        System.out.println("Новая площадь: " + circle1.getArea());

        // Изменение свойств rectangle2
        rectangle2.setColor("purple");
        rectangle2.setWidth(8.0);
        System.out.println("Измененный прямоугольник 2: " + rectangle2);
        System.out.println("Новая площадь: " + rectangle2.getArea());

        // Изменение свойств triangle2
        triangle2.setColor("green");
        triangle2.setSide1(6.0);
        triangle2.setSide2(8.0);
        triangle2.setSide3(10.0);
        System.out.println("Измененный треугольник 2: " + triangle2);
        System.out.println("Новая площадь: " + triangle2.getArea());
        System.out.println("Является прямоугольным: " + triangle2.isRightTriangle());

        // Проверка даты создания
        System.out.println("\n=== ДАТЫ СОЗДАНИЯ ===");
        System.out.println("Дата создания circle1: " + circle1.getDateCreated());
        System.out.println("Дата создания rectangle3: " + rectangle3.getDateCreated());
        System.out.println("Дата создания triangle2: " + triangle2.getDateCreated());
    }

    // Вспомогательный метод для вывода информации о круге
    private static void printCircleInfo(Circle circle, String name) {
        System.out.println(name + ": " + circle);
        System.out.println("Площадь: " + String.format("%.2f", circle.getArea()));
        System.out.println("Периметр: " + String.format("%.2f", circle.getPerimeter()));
        System.out.println("Диаметр: " + String.format("%.2f", circle.getDiameter()));
        System.out.println();
    }

    // Вспомогательный метод для вывода информации о прямоугольнике
    private static void printRectangleInfo(Rectangle rectangle, String name) {
        System.out.println(name + ": " + rectangle);
        System.out.println("Площадь: " + String.format("%.2f", rectangle.getArea()));
        System.out.println("Периметр: " + String.format("%.2f", rectangle.getPerimeter()));
        System.out.println();
    }

    // Вспомогательный метод для вывода информации о треугольнике
    private static void printTriangleInfo(Triangle triangle, String name) {
        System.out.println(name + ": " + triangle);
        System.out.println("Площадь: " + String.format("%.2f", triangle.getArea()));
        System.out.println("Периметр: " + String.format("%.2f", triangle.getPerimeter()));
        System.out.println("Прямоугольный: " + triangle.isRightTriangle());
        System.out.println("Равносторонний: " + triangle.isEquilateral());
        System.out.println("Равнобедренный: " + triangle.isIsosceles());
        System.out.println();
    }
}