public class zeroTOend {
    public static void main(String[] args) {

        int[] arr = {1, 0, 3, 4, 0, 5};
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[count];
                arr[count] = arr[i];
                arr[i] = temp;
                count++;
            }
        }

        System.out.print("Output: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}