import java.util.Scanner;

public class EvenoddArray {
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

        System.out.println("Even numbers:");
        for(int i = 0; i < n; i++) {
            if(arr[i] % 2 == 0) {
                System.out.println(arr[i] + " is Even ");
            }else {
                System.out.println(arr[i] + " is Odd");
            }
        }
    }
}