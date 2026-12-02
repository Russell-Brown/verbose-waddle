/*
This code is provided to give you a
starting place. It should be modified.
*/
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main
{
	public static void main(String[] args) 
	{
		int rows;
		int columns;

		int[][] matrixA; //Top matrix
		int[][] matrixB; //Bottom matrix
		int[][] matrixC; //Added together matrix


		//Open the file given on the command prompt
		//Path path = Paths.get(args[0]); Commented out b/c I dont use CL.
		Path path = Paths.get("C:\\Users\\Rtb32\\Desktop\\ConcurrencyMatrixAddition\\untitled\\src\\matrix1.txt");

		Scanner inFile = null;
		try {
			inFile =  new Scanner(path);
		} catch(IOException e) {
			System.out.println("IOException occurred. Check your file name and/or path.");
			System.exit(1);
		}

		rows = inFile.nextInt();
		columns = inFile.nextInt();
		matrixA = readInMatrix(rows, columns, inFile);
		matrixB = readInMatrix(rows, columns, inFile);

		//get rows and columns
		//readInMatrix()
		//readInMatrix() 2

		//boundary logic should be here and passed to each thread when its initialized
		//determine quadrant boundaries
		//pass each quadrant to thread1/2/3/4
					//each thread will add its corresponding quadrant from each matrix
					// together. Q1 on both matrices is added by T1.
		//Build 3rd matrix using quadrants from each thread
		//join()
		//
	}	

	public static int[][] readInMatrix(int rows, int columns, Scanner inFile)
	{
		int[][] toReturn = new int[rows][columns];
		//
		return toReturn;
	}

	public static void print2dArray(int[][] matrix)
	{
		
	}

}