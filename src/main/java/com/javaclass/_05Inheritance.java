package com.javaclass;

public class _05Inheritance {

//-                                          Inheritance

//`                     Inheritance is a mechanism where one class acquires
//`                     the properties and behaviors of another class.

//`                     Inheritance enables you to define a general 'super class'
//`                     and later extend it to more specialized 'subclasses'.

//`                     Code in a superclass does not have to be re-written in its subclasses.
//`                     This greatly reduces the amount of code lines needed in a Java program.

//`                     In the example below, the subclass Circle is declared with the 'extends' keyword
//`                     followed by the class name Shape. Shape is the superclass or the class Circle
//`                     inherits attributes from.

}

                        class Circle extends Shape{
                            private double radius;

                            public double getRadius() {
                                return radius;
                            }

                            public void setRadius(double radius) {
                                this.radius = radius;
                            }
                        }

                        class Shape {
                            private String color = "green";
                            private double area;
                            private boolean filled;

                            public String getColor() {
                                return color;
                            }

                            public void setColor(String color) {
                                this.color = color;
                            }

                            public double getArea() {
                                return area;
                            }

                            public void setArea(double area) {
                                this.area = area;
                            }

                            public boolean isFilled() {
                                return filled;
                            }

                            public void setFilled(boolean filled) {
                                this.filled = filled;
                            }

                            @Override
                            public String toString() {
                                return "Shape{" +
                                        "color='" + color + '\'' +
                                        ", area=" + area +
                                        ", filled=" + filled +
                                        '}';
                            }
                        }



                        class App{
                            public static void main(String[] args) {

                                Circle circle = new Circle();
                                circle.setColor("Blue");
                                circle.setArea(5);
                                circle.setFilled(true);
                                circle.setRadius(10);

                                System.out.println(circle);
                            }
                        }

//-                                 More on Inheritance

//`             All Java classes inherit from the Object class automatically.

//`             In Java a class can only Inherit from one other class (Single Inheritance)

//`             In Java inheriting a class is more commonly described as extending a class

//`             Subclasses are also called 'child' classes. Superclasses are also called
//`             `Parent' classes.
