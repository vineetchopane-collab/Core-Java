package MethodOverriding;

public class AnimalDriver {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();
    }
}

//How does Method Overriding work?
//1. Animal is the parent class.
//2. Dog is the child class.
//3. Both classes have the same method name sound().
//4. Both methods have the same parameters.
//5. The Dog class provides its own implementation of the parent's sound() method.
