public class Secondmax {
    public static void main(String [] args ){
        int [] arr={1,3,5,9,2,11};
        int max = Integer.MIN_VALUE ;
        int secmax = InternalError.MIN_VALUE;
        int thmax =Integer.MIN_VALUE;

 

    for(int i=1; i < arr.length; i++ ){
        if(arr[i]>max){
            thmax =secmax;
            secmax=max;
            max=arr[i];
        }
        else if(arr[i]>secmax && arr[i] !=max){
            thmax=secmax;
            secmax=arr[i];
        }
        else if (arr[i] > thmax && arr[i]!=secmax && arr[i])
    }
       System.out.println("second maxium:" +secmax);

       
    
    }
}