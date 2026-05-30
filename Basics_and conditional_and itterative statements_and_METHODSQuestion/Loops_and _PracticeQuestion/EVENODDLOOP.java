public class EVENODDLOOP {
    public static void main(String[] args) {

        int i = 1;

        while(i <= 100) {

            if(i % 2 == 0) {
                System.out.println(i + " Even");
            } else {
                System.out.println(i + " Odd");
            }

            i++;
        }

    }
}