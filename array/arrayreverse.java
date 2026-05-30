public class arrayreverse{
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int L = 2, H = 5;

        while (L < H) {
            int temp = arr[L];
            arr[L] = arr[H];
            arr[H] = temp;
            L++;
            H--;
        }

        System.out.print("Output: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}