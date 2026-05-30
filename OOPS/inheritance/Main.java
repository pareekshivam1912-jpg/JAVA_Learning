package inheritance;

public class Main {
    public static void main(String[] args) {

        
        shape s = new shape();
        s.area(5);       
        s.area(4, 6);     

        System.out.println();

    
        shape s1 = new Circle();
        s1.display();

        shape s2 = new Rectangle();
        s2.display();
    }
}