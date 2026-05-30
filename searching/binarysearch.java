public class binarysearch {

    public static int Search(int[] arr, int key, int low, int high) {

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key)
                return mid;
            else if (arr[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int t = 11;

        for (int i = 0; i < arr.length; i++) {

            int temp = t - arr[i];

            
            int nextIndex = Search(arr, temp, i + 1, arr.length - 1);

            if (nextIndex != -1) {
                System.out.println(i + " , " + nextIndex);
                return;
            }
        }

        System.out.println("No pair found");
    }
}