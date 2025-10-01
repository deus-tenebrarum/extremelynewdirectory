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

        // Вывод информации о кругах
        System.out.println("=== КРУГИ ===");
        System.out.println("Круг 1: " + circle1);
        System.out.println("Площадь: " + circle1.getArea());
        System.out.println("Периметр: " + circle1.getPerimeter());
        System.out.println("Диаметр: " + circle1.getDiameter());
        System.out.println();

        System.out.println("Круг 2: " + circle2);
        System.out.println("Площадь: " + circle2.getArea());
        System.out.println("Периметр: " + circle2.getPerimeter());
        System.out.println();

        System.out.println("Круг 3: " + circle3);
        System.out.println("Площадь: " + circle3.getArea());
        System.out.println("Периметр: " + circle3.getPerimeter());
        System.out.println();

        // Вывод информации о прямоугольниках
        //System.out.println("=== ПРЯМОУГОЛЬНИКИ ===");
        //System.out.println("Прямоугольник 1: " + rectangle1);
        //System.out.println("Площадь: " + rectangle1.getArea());
        //System.out.println("Периметр: " + rectangle1.getPerimeter());
        //System.out.println();

        System.out.println("Прямоугольник 2: " + rectangle2);
        System.out.println("Площадь: " + rectangle2.getArea());
        System.out.println("Периметр: " + rectangle2.getPerimeter());
        System.out.println();

        System.out.println("Прямоугольник 3: " + rectangle3);
        System.out.println("Площадь: " + rectangle3.getArea());
        System.out.println("Периметр: " + rectangle3.getPerimeter());
        System.out.println();

        // Демонстрация работы методов
        System.out.println("=== ДЕМОНСТРАЦИЯ МЕТОДОВ ===");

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

        // Проверка даты создания
        System.out.println("\nДата создания circle1: " + circle1.getDateCreated());
        System.out.println("Дата создания rectangle3: " + rectangle3.getDateCreated());
    }
}