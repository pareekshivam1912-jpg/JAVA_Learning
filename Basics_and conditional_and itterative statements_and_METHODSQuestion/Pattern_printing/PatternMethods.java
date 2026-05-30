public class PatternMethods {
  void squarePattern() {
        int n = 4;

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    void trianglePattern(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    int triangleCount(int n) {
        int count = 0;

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
                count++;
            }
            System.out.println();
        }
        return count;
    }

    int pattern() {
        int n = 3;

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        return n;
    }

    public static void main(String[] args) {

        PatternMethods obj = new PatternMethods();

        obj.squarePattern();
        obj.trianglePattern(5);

        int total = obj.triangleCount(4);
        System.out.println("Total stars = " + total);

        int size = obj.pattern();
        System.out.println("Size used = " + size);
    }

  
}