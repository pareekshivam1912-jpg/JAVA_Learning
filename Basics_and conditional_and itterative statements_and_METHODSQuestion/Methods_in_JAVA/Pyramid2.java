public  class Pyramid2 {

    static void printPattern(int n) {
        if (n == 0) return;

        printSpaces(5 - n);
        printStars(2 * n - 1);
        System.out.println();

        printPattern(n - 1);
    }

    static void printSpaces(int count) {
        if (count == 0) return;

        System.out.print(" ");
        printSpaces(count - 1);
    }

    static void printStars(int count) {
        if (count == 0) return;

        System.out.print("*");
        printStars(count - 1);
    }

    public static void main(String[] args) {
        printPattern(5);
    }
} 
    

