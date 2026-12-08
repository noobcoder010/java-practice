abstract class Animal {

    abstract void makeSound();

}

class Dog extends Animal {

    void makeSound() {
        System.out.println("Dog barks");
    }

}

class Cat extends Animal {

    void makeSound() {
        System.out.println("Cat meows");
    }

}

class main{

    public static void main(String[] args) {

        Dog d = new Dog();
        d.makeSound();

        Cat c = new Cat();
        c.makeSound();

    }
}