public class SUMDIGIT {
	public static void main(String[] args) {
	
	int n=464877;
	int s=0;
	
	do{ 
	    int d=n%10;
	    s+=d;
	    n= n/10;
	  }
	  while(n!=0);
		
	  System.out.println("sum:"+s);
	}
   }	 