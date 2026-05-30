public class APSERIES {
    public static void main(String[] args) {

        int a = 2;           
	int d = 3;
        int n = 18;   

        for(int i = 0; i < n; i++) {
            System.out.print(a + " ");
            a = a + d;
        }
    }
}