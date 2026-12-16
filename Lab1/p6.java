public class p6{
    public static void main(String args[])
    {
         int[][] matrixA = {
            {1, 2},
            {3, 4}
        };

        int[][] matrixB = {
            {5, 6},
            {7, 8}
        };

        int result1[][] = addMatrices(matrixA,matrixB);
        displayMatrix(result1);

        int result2[][] = multiplyMatrices(matrixA,matrixB);
        displayMatrix(result2);


    }
    public static int[][] addMatrices(int[][] a,int[][] b)
    {
        int rows = a.length;
        int cols = a[0].length;
        int result[][] = new int[rows][cols];   
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                result[i][j] = a[i][j]+b[i][j];
            }
            
        }
        return result;
    }
    public static int[][] multiplyMatrices(int[][] a, int[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

       public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int element : row) {
                System.out.print(element + "\t");
            }
            System.out.println();
        }
       }
}