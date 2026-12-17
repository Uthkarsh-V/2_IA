package com.example;

public class App {
    public double circle(double radius) {
        return 3.14 * radius * radius;
    }

    public double square(double side) {
        return side * side;
    }

    public static void main(String[] args) {
        System.out.println("Hello from Java application in Docker!");
    }
}
