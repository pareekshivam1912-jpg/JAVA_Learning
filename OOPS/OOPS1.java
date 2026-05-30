class Car {
    String brand;
    int year;

    Car(String b, int y) {
        brand = b;
        year = y;
    }

    void display() {
        System.out.println("Car: " + brand + " " + year);
    }
}

class Student {
    String name;
    int rollNo;

    Student(String n, int r) {
        name = n;
        rollNo = r;
    }

    void display() {
        System.out.println("Student: " + name + " " + rollNo);
    }
}

class Employee {
    String name;
    double salary;

    Employee(String n, double s) {
        name = n;
        salary = s;
    }

    void display() {
        System.out.println("Employee: " + name + " " + salary);
    }
}

class Animal {
    String type;
    String sound;

    Animal(String t, String s) {
        type = t;
        sound = s;
    }

    void display() {
        System.out.println("Animal: " + type + " " + sound);
    }
}

class Patient {
    String name;
    String disease;

    Patient(String n, String d) {
        name = n;
        disease = d;
    }

    void display() {
        System.out.println("Patient: " + name + " " + disease);
    }
}

public class OOPS1 {
    public static void main(String[] args) {
        Car c = new Car("BMW", 2024);
        Student s = new Student("Shivam", 101);
        Employee e = new Employee("Rahul", 50000);
        Animal a = new Animal("Dog", "Bark");
        Patient p = new Patient("Amit", "Fever");

        c.display();
        s.display();
        e.display();
        a.display();
        p.display();
    }
}