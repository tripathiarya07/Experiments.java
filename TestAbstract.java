/*  class Student {
    String name;
    int age;
    Student(){
        this.name="Shakeeb";
        this.age=25;
    }
    Student(String name, int age){
        this.name=name;
        this.age=age;
    }
    Student(Student s){
        this.name=s.name;
        this.age=s.age;
    }
    void Display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
        public static void main(String[] args) {
            Student s1 = new Student();
            s1.Display();
            Student s2 = new Student("Chandan", 24);
            s2.Display();
            Student s3 = new Student(s2);
            s3.Display();
        }
    
}/* */
/*abstract class Phone {                 // abstract class
    abstract void call();              // abstract method
}

class SmartPhone extends Phone {       // extends
    @Override
    void call() {
        System.out.println("Calling via VoLTE");
    }
}

public class TestAbstract {
    public static void main(String[] args) {
        Phone p = new SmartPhone();    // upcasting allowed
        p.call();                      // prints: Calling via VoLTE
    }
}  */
/*abstract class Animal {
    abstract void sound();        // abstract method

    void sleep() {                // concrete method
        System.out.println("Sleeping...");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
}

public class TestAbstract {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();   // Bark
        a.sleep();   // Sleeping...
    }
}*/
/*abstract class Shape {
    abstract void draw();  // abstract method
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Test {
    public static void main(String[] args) {
        Shape s = new Circle();  // abstraction
        s.draw();
    }
}
*/
/*class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Test {
    public static void main(String[] args) {
        Animal a = new Dog();  // Upcasting
        a.sound();  // Output: Dog barks (runtime polymorphism)
    }
}
*/
class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    double add(double a, double b) {
        return a + b;
    }
}

class Test {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(5, 10));
        System.out.println(c.add(5.5, 6.5));
    }
}

