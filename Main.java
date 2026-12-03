/*
This code is provided to give you a
starting place. It should be modified.
*/
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		int rows;
		int columns;

		int[][] matrixA; //Top matrix
		int[][] matrixB; //Bottom matrix

		//Open the file given on the command prompt
		Path path = Paths.get(args[0]);
		//Path path = Paths.get("ConcurrencyMatrixAddition\\untitled\\src\\matrix1.txt"); //testing

		//Create new scanner to read in the matrices
		Scanner inFile = null;
		try {
			inFile = new Scanner(path);
		} catch (IOException e) {
			System.out.println("IOException occurred. Check your file name and/or path.");
			System.exit(1);
		}

		//Get rows and columns from first 2 ints
		rows = inFile.nextInt();
		columns = inFile.nextInt();

		//Reads in top half to matrixA, then bottom half to matrixB
		matrixA = readInMatrix(rows, columns, inFile);
		matrixB = readInMatrix(rows, columns, inFile);

		//Remember
		inFile.close();

		int[][] matrixC = new int[rows][columns];

		//Initialize the 4 threads with the relevant information they need
		//determineBoundaries is called inside the args since I felt it was cleaner
		ThreadOperation T1 = new ThreadOperation(determineBoundaries(rows, columns, 1), matrixA, matrixB, matrixC, 1);
		ThreadOperation T2 = new ThreadOperation(determineBoundaries(rows, columns, 2), matrixA, matrixB, matrixC, 2);
		ThreadOperation T3 = new ThreadOperation(determineBoundaries(rows, columns, 3), matrixA, matrixB, matrixC, 3);
		ThreadOperation T4 = new ThreadOperation(determineBoundaries(rows, columns, 4), matrixA, matrixB, matrixC, 4);

		//Start each thread
		T1.start();
		T2.start();
		T3.start();
		T4.start();

		//No way an IE could occur, so I didnt try/catch these
		//wait for each thread to finish
		T1.join();
		T2.join();
		T3.join();
		T4.join();

		print2dArray(matrixC);
	}//main()

	public static int[][] readInMatrix(int rows, int columns, Scanner inFile) {
		int[][] toReturn = new int[rows][columns];
		//Nested for loop to only get one matrix at a time
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < columns; j++) {
				toReturn[i][j] = inFile.nextInt();
			}
		}
		return toReturn;
	}//readInMatrix()

	public static void print2dArray(int[][] matrix) {
		System.out.printf("%2d %2d", matrix.length, matrix[0].length);
		//Same for loop as above just with printf instead
		for (int i = 0; i < matrix.length; i++) {
			System.out.println();
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.printf("%2d ", matrix[i][j]);
			}
		}
	}//print2dArray()

	public static int[] determineBoundaries(int rows, int columns, int quadInd) {
		//  (rowStart, rowEnd, columnStart, columnEnd)
		int[] quadBounds = new int[4];

		//determine if rows and columns are evens or odds
		//if even rows
		if (rows % 2 == 0) {
			if (quadInd == 1 || quadInd == 2) {
				quadBounds[0] = 0;
				quadBounds[1] = rows / 2 - 1;
			}
			if (quadInd == 3 || quadInd == 4) {
				quadBounds[0] = rows / 2;
				quadBounds[1] = rows - 1;
			}
		}
		//if odd rows
		if (rows % 2 != 0) {
			if (quadInd == 1 || quadInd == 2) {
				quadBounds[0] = 0;
				quadBounds[1] = rows / 2;
			}
			if (quadInd == 3 || quadInd == 4) {
				quadBounds[0] = rows / 2 + 1;
				quadBounds[1] = rows - 1;
			}
		}
		//if even columns
		if (columns % 2 == 0) {
			if (quadInd == 1 || quadInd == 3) {
				quadBounds[2] = 0;
				quadBounds[3] = columns / 2 - 1;
			}
			if (quadInd == 2 || quadInd == 4) {
				quadBounds[2] = columns / 2;
				quadBounds[3] = columns - 1;
			}
		}
		//if odd columns
		if (columns % 2 != 0) {
			if (quadInd == 1 || quadInd == 3) {
				quadBounds[2] = 0;
				quadBounds[3] = columns / 2;
			}
			if (quadInd == 2 || quadInd == 4) {
				quadBounds[2] = columns / 2 + 1;
				quadBounds[3] = columns - 1;
			}
		}
		//Every thread should have its rowStart, rowEnd, columnStart, columnEnd
		return quadBounds;
	}//determineBoundaries()
}//Main