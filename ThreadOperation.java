public class ThreadOperation extends Thread
{
    int rows;
    int columns;
    int[][] a,b,c;
    int quadInd;
    public void ThreadOperation(int rows, int columns, int[][] a, int[][] b, int[][]c, int quadInd)
    {
        this.rows = rows;
        this.columns = columns;
        this.a = a; //first matrix (top half)
        this.b = b; //second matrix (bottom half)
        this.c = c; //third matrix, a+b
        this.quadInd = quadInd; //Tells the thread which quadrant its working with

    }
    //Constructor should have rows, columns, 3 matrices, and a quadrant indicator

    public void run()
    {
        //The following doesnt work
        int rowBoundary;
        int columnBoundary;
        if(this.quadInd == 1 || this.quadInd == 2)
        {
            rowBoundary = this.rows / 2;
        }
        if(this.quadInd == 1 || this.quadInd == 3)
        {
            columnBoundary = this.columns / 2;
        }
        if (this.quadInd == 3 || this.quadInd == 4)
        {
            rowBoundary = this.rows % 2;
        }
        if (this.quadInd == 2 || this.quadInd == 4)
        {
            columnBoundary = this.columns % 2;
        }
        for()
        {
            for()
            {

            }
        }
        //determine boundaries of indicated quadrant
        //nested for loop to cycle through [row][column] and a[i][j]+b[i][j] = c[i][j]
    }//run()
}//ThreadOperation
