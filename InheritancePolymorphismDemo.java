class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}


class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

class Bird extends Animal {
    void sound() {
        System.out.println("Bird chirps");
    }
}


abstract class Shape {
    abstract void draw();

    void display() {
        System.out.println("This is a shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle");
    }
}

class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing a rectangle");
    }
}



interface Printable {
    void print();
}

interface Showable {
    void show();
}

class Document implements Printable, Showable {
    public void print() {
        System.out.println("Printing document");
    }

    public void show() {
        System.out.println("Showing document");
    }
}





class Lion extends Animal {
    void sound() {
        System.out.println("Lion roars");
    }
}




public class InheritancePolymorphismDemo {
    public static void main(String[] args) {
       
       Animal myAnimal = new Lion(); // Upcasting
        myAnimal.sound(); // Calls Lion's overridden method at runtime
    
        // Single inheritance
        Dog dog = new Dog();
        dog.sound();

        // Hierarchical inheritance
        Cat cat = new Cat();
        cat.sound();

        Bird bird = new Bird();
        bird.sound();

        // Abstract class
        Shape shape1 = new Circle();
        shape1.draw();
        shape1.display();

        Shape shape2 = new Rectangle();
        shape2.draw();
        shape2.display();

        // Interfaces
        Document doc = new Document();
        doc.print();
        doc.show();

        // Dynamic method dispatch
        Animal animal = new Lion(); // Upcasting
        animal.sound(); // Calls Lion's overridden method
    }
}