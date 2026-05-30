public class LABLE3 {
    public static void main(String[] args) {

        outer:
        for(int i = 1; i <= 5; i++) {
            for(int j = 1; j <= 5; j++) {

                if(i * j == 12) {
                    System.out.println("Condition match stop");
                    break outer;   
                }

                System.out.println(i + " * " + j);
            }
        }
    }
}