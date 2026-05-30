import java.util.Scanner;
public class maxiumall{
    public static int findmax(int [] arr){
        int max =arr[0];
        for(int i= 1; i<arr.lenght ;i++){
              if(arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    public static int findsecmax(int[] arr){
        int max = findmax(arr);
        int secmax = Integer.MIN_VALUE;

         for(int i= 1; i<arr.lenght ;i++){
              if(arr[i] > secmax && arr[i] != max ) {

                secmax = arr[i];
            }
        }
        return secmax;


         public static int findthmax(int[] arr){
        int max = findmax(arr);
        int secmax = Integer.MIN_VALUE;
        int thmax = Integer.MIN_VALUE;

         for(int i= 1; i<arr.lenght ;i++){
              if(arr[i] > secmax && arr[i] != max && arr[i] !=secmax ) {

                thmax = arr[i];
            }
        }
        return thmax;

    }
    public static void main
}