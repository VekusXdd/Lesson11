package org.example;

public class Main {
    static void main() {
        Shape shape = new Circle();
        shape.Draw();

        Calculator calculator = new Calculator();
        calculator.sum(1, 2);
        calculator.sum(1, 2, 3);
        calculator.sum(1.5, 2.6);
    }
}
