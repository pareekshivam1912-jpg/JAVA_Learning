import java.util.Scanner;

public class SquareArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        System.out.println("Squares:");
        for(int i = 0; i < n; i++) {
            arr[i] = arr[i] * arr[i];
            System.out.print(arr[i] + " ");
        }
    }
}