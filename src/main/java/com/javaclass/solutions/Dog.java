package com.javaclass.solutions;

public class Dog extends Animal{
    //!create variables for
    //name
    String name;
    //age
    int age;
    //sound
    String sound;
    //isSleeping
    boolean isSleeping;

    public Dog(String name, int age, String sound, boolean isSleeping) {
        super(name, age, sound, isSleeping);
    }
}
