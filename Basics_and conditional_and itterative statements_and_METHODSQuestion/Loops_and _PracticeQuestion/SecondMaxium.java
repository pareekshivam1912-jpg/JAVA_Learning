public class SecondMaxium {
     public static void main (String[] args){
	int a= 10 ,b=20, c=15;
	int secondmax =(a>b)?((b>c)?b:(a>c? c:a)): ((a>c)?a:(b>c?c:b));
	System.out.println(secondmax);
}
}