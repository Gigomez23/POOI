package models;
import models.Animal;

public class Cat extends Animal{
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println("Meow Meow");
    }
}
