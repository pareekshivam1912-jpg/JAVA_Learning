public class Result {
    public static void main(String[] args) {

        int marks = 78;

        switch (marks / 10) {

            case 10:
            case 9:{
                System.out.println("A");
                break;
		   }
	    
            case 8:{
                System.out.println("B");
                break;
                   }
            case 7:
            case 6:{
                System.out.println("C");
                break;
                   }
	    case 5:
            case 4:{
                System.out.println("D");
                break;
                   }

            default:{
                System.out.println("Fail");
         	    }
	}
    }
}