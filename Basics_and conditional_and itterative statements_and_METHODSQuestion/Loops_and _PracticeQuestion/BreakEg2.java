public class BreakEg2 {
    public static void main(String[] args) {

        int num;
        int i = 0;

        while(i < 5) {

            if(i == 0) num = 5;
            else if(i == 1)
			 num = 8;

            else if(i == 2) 
			 num = 12;

            else if(i == 3)
			 num = -3;

            else 
			 num = 9;

            if(num < 0) {
                break;
            }

            System.out.println(num);
            i++;
        }
    }
}