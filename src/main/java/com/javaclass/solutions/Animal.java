package com.javaclass.solutions;

public class Animal {
    //name
    String name;
    //age
    int age;
    //sound
    String sound;
    //isSleeping
    boolean isSleeping;

    public Animal(String name, int age, String sound, boolean isSleeping) {

        this.name = name;
        this.age = age;
        this.sound = sound;
        this.isSleeping = isSleeping;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSound() {
        return sound;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    public boolean isSleeping() {
        return isSleeping;
    }

    public void setSleeping(boolean sleeping) {
        isSleeping = sleeping;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", sound='" + sound + '\'' +
                ", isSleeping=" + isSleeping +
                '}';
    }
}
