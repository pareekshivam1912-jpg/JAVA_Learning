public class Pyramid {

    static void printPyramid(int n, int i) {
        if (i > n) return;

        printSpaces(n - i);
        printStars(2 * i - 1);

        System.out.println();

        printPyramid(n, i + 1);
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
        printPyramid(5, 1);
    }
}