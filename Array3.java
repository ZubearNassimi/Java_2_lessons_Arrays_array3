package Arrays;

/**
 * This class +++Insert Description Here+++
 *
 * @author Zubear Nassimi
 */
public class Array3 
{
    public static void main(String[]args)
    {
        int myArray[][] = new int[2][3];    // an array with 2 rows and 3 columns
        
        for (int row = 0; row < myArray.length; row++)
        {
            for (int col = 0; col < myArray[0].length; col++)
            {
                myArray[row][col] = (row + 1) * col;
            }
        }
        
        for (int row = 0; row < myArray.length; row++)
        {
            for (int col = 0; col < myArray[0].length; col++)
            {
                System.out.println(myArray[row][col]);
            }
        }
    }

}
