public class ContinueEg4 {
    public static void main(String[] args) {

        int a = 5, b = -3, c = 7, d = -1, e = 9;

        for(int i = 1; i <= 5; i++) {

            int num = 0;

            if(i == 1) 
			num = a;

            if(i == 2) 
			num = b;

            if(i == 3) 
			num = c;

            if(i == 4)
		 	num = d;

            if(i == 5)
 			num = e;


            if(num < 0) {
                continue;
            }

            System.out.println(num);
        }
    }
}