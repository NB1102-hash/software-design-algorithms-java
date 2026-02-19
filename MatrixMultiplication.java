/************************************************************************
 * MatrixMultipication.java
 * 
 * This program  takes two matrices represented as 2D arrays and returns the matrix product as a 2D array.
 ************************************************************************/

import java.util.Arrays;   // This class is imported to allow array manipulation

// The following class contains methods that allow matrix multiplication and produces the result
public class MatrixMultiplication 
{
    // This method allows for matrix input
    public static double[][] multiplyMatrices(double[][] A, double[][] B) 
    {  
        int rowsA = A.length;
        int colsA = A[0].length;
        int rowsB = B.length;
        int colsB = B[0].length;

        
        if (colsA != rowsB) 
        {
            System.out.println("Matrices have incompatible dimensions for multiplication.");
            return null;    // Null is returned for matrices with dimensions that do not allow multiplication
        }

        double[][] result = new double[rowsA][colsB];

        
        for (int i = 0; i < rowsA; i++) // Iterate through rows of matrix A
        {                
            for (int j = 0; j < colsB; j++) // This goes through columns in MatB
            {           
                for (int k = 0; k < colsA; k++) // This goes through columns of MatA
                {       
                    result[i][j] += A[i][k] * B[k][j];  // Calculates the dot product of row i in MatA and column j in MatB
                }
            }
        }

        return result;
    }


    public static void main(String[] args) 
    {        
        // Matrices for code testing
        double[][] A = 
        {
            {1, 2},
            {4, 5}
        };

        double[][] B = 
        {
            {7, 8},
            {9, 10}
        };
        
        

       // This function carries out the multiplication
        double[][] result = multiplyMatrices(A, B);

        // Displays the results of the multiplication
        if (result != null) 
        {
            System.out.println("Matrix Product:");
            System.out.println(Arrays.deepToString(result));
        }
    }
}
