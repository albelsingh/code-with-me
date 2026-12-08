package org.java.java17feature;

/**
 * Sealed classes are used to restrict inheritance and
 * define a controlled class hierarchy in Java.
 */
 sealed class Shape
        permits Circle, Rectangle {
    public void draw() {
        System.out.println("Drawing shape");
    }
}
final class Circle extends Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}
non-sealed class Rectangle extends Shape {
public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

class Square extends Rectangle {
    public void draw() {
        System.out.println("Drawing Square");
    }
}

