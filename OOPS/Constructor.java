class Employee {

    int id;
    String name;
    double salary;

    // Non Parameterized Constructor
    public Employee() {
        this.id = 0;
        this.name = "No person";
        this.salary = 0.0;
    }

    // Parameterized Constructor
    public Employee(int id, String name, double salary) {
        this.id = id;           
        this.name = name;
        this.salary = salary;
    }

    // Copy Constructor
    public Employee(Employee e) {
        this.id = e.id;
        this.name = e.name;
        this.salary = e.salary;
    }

    void display() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
    }
}

public class Constructor {
    public static void main(String[] args) {

        
        Employee e1 = new Employee();
        System.out.println("Non-Parameterized:");
        e1.display();

        System.out.println();

        
        Employee e2 = new Employee(101, "Shivam Pareek", 50000);
        System.out.println("Parameterized:");
        e2.display();

        System.out.println();

        
        Employee e3 = new Employee(e2);
        System.out.println("Copy Constructor:");
        e3.display();
    }
}