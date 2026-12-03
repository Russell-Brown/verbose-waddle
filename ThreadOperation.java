public class ThreadOperation extends Thread
{
    int[] quadBounds;
    int[][] a,b, c;
    int quadInd;

    //Constructor
    public ThreadOperation(int[] bounds, int[][] a, int[][] b, int[][]c, int quadInd)
    {
        this.quadBounds = bounds;
        this.a = a; //first matrix (top half)
        this.b = b; //second matrix (bottom half)
        this.c = c; //Added matrix (result of a + b)
        this.quadInd = quadInd; //Tells the thread which quadrant its working with
                                //Only used for the determineBoundaries(), could probably just use
                                //an identifier from the object itself instead
    }


    public void run()
    {
        //nested for loop to cycle through [row][column] and a[i][j]+b[i][j] = c[i][j]
        for(int i = this.quadBounds[0]; i <= this.quadBounds[1]; i++)
        {
            for(int j = this.quadBounds[2]; j <= this.quadBounds[3]; j++)
            {
                this.c[i][j] = this.a[i][j] + this.b[i][j];
            }
        }
    }//run()
}//ThreadOperation
