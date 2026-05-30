public class countprime {
     public static void main(String[] args) {

        int[] arr = {13,54 ,65 ,87 ,34, 98 ,76 ,45 , 6};
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            if (num <= 1) {
                continue;
            }
            int j;

            for (j = 2; j <= num / 2; j++) {
                if (num % j == 0) {
                    break;
                }
            }
            if (j > num / 2) {
                count++;
            }
        }
        System.out.println("prime numbers  " + count);
    }
}