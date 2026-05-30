package inheritance;

public class shape {

    
    public void area(double r){
        System.out.println("Circle Area = " + (3.14 * r * r));
    }

    public void area(double l, double b){
        System.out.println("Rectangle Area = " + (l * b));
    }


    public void display(){
        System.out.println("This is a shape");
    }
}