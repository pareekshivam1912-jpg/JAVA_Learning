public class ArraySum{
    public static void main(String[] args){
        int[] arr ={1,2,3,4,5};
        int target =9; 
        int n =arr.length;

        for(int i=0; i < n ;i++){
            for(int j=i+1; j <n; j++){
    
            if(arr[i] + arr[j] == target){
                System.out.println("pairs are :"+arr[i] + " +" + arr[j]);
            }
        } 
        }
    }
}