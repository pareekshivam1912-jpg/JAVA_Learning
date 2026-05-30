public class FIBONACCI {
public static void main (String[] args){

	 int n1=0, n2=1, n3;
	 int i=1;

	System.out.println(n1);
	System.out.println(n2);

	while(i<=22){
			n3=n1+n2;
			System.out.println(n3);

			n1=n2;
			n2=n3;
			i++;
		}
	}
 }
