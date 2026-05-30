public class CHECK{
    public static void main(String[] args) {
        char ch = 'C'; 

      
        if (ch >= 'A') {
            if (ch <= 'Z') {
                System.out.println(ch + " is an alphabet");
                return;
            }
        }

  
        if (ch >= 'a') {
            if (ch <= 'z') {
                System.out.println(ch + " is an alphabet");
                return;
            }
        }

    
        if (ch >= '0') {
            if (ch <= '9') {
                System.out.println(ch + " is a num");
                return;
            }
        }

        
        System.out.println(ch + " is a special");
    }
}