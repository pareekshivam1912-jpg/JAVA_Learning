import java.util.Scanner;

public class twoDsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = {
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9}
        };

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int i = 0;
        int j = arr[0].length - 1;

        for (; i < arr.length && j >= 0; ) {
            if (arr[i][j] == key) {
                System.out.println("Element found at position: (" + i + ", " + j + ")");
                return;
            } 
            else if (arr[i][j] > key) {
                j--; // move left
            } 
            else {
                i++; // move down
            }
        }

        System.out.println("Element not found");

        sc.close();
    }
}