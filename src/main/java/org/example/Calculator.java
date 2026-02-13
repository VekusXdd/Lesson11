package org.example;

public class Calculator {
    public int sum(int a, int b) {
        System.out.println("Вызывается перегрузка с двумя интами");
        return a + b;
    }
    public double sum(double a, double b) {
        System.out.println("Вызывается перегрузка с двумя даблами");
        return a + b;
    }

    public int sum(int a, int b, int c) {
        System.out.println("Вызывается перегрузка с тремя интами");
        return a + b + c;
    }
}
