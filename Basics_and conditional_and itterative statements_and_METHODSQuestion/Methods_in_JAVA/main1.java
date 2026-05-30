public class main1 {
    public static void printpattern(int n,int i){
        if(i>n)return;
         printpattern(n-1);
         printstar(i);
         System.out.println();
         printpattern(n, i+1);
    
    }
    public staic void printstar(int n){
        if(n==0)return;
        System.out.print("*");
        printstar(n-1);
    }
    public static void main(String  args)
}
