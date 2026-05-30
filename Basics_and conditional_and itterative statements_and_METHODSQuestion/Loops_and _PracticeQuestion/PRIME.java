public class PRIME{
    public static void main (String[] args){
       int n=8;
       int i=2;
       while(i<n){
            if(n%i==0){
                System.out.println("not prime");
            }
            i++;
       }
            System.out.println("is prime");
    }
}