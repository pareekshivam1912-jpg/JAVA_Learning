public class MATRIX{
    public static void main(String[] args) {

        int[][] matrix = {
            {5, 3, 2},
            {7, 0, 8},
            {4, 6, 9}
        };

        outer:
        for(int i = 0; i < matrix.length; i++) {
	inner:
            for(int j = 0; j < matrix[i].length; j++) {

                if(matrix[i][j] == 0) {
                    System.out.println("0 found Terminating");
                    break outer;
                }

                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}