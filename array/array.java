import java.util.Scanner;

public class array{
    public static void main(String[] args ){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter size of array");
        int size =sc.nextInt();
        int [] arr =new int [size];
        for(int i=0 ; i<=size ;i++){
            System.out.println("Enter value at index:" +i+ ":");
            arr[i]=sc.nextInt();
        }
        for (int i= 0;i<size;i++){
            System.out.println("index" +i+ "="+ arr[i]);
        }
        
    }
}