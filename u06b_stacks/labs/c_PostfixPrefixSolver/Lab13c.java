//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class -
//Lab  -

import java.util.Scanner;
import static java.lang.System.*;

public class Lab13c
{
	public static void main ( String[] args )
	{
		//add test cases
      ExpressionSolver test = new ExpressionSolver();
      out.println("2 7 + 1 2 + + = " + test.solvePostfix("2 7 + 1 2 + +"));
      out.println("1 2 3 4 + + - = " + test.solvePostfix("1 2 3 4 + + -"));
      out.println("9 3 * 8 / 4 + = " + test.solvePostfix("9 3 * 8 / 4 +"));
      out.println("19 3 / 2 * 7 9 * + 43 - = " + test.solvePostfix("19 3 / 2 * 7 9 * + 43 -"));
      out.println("35 5 + 2 * 4 / 19 + = " + test.solvePostfix("35 5 + 2 * 4 / 19 +"));
      out.println("2.3 49.2 + 0.27 * 9 2 / + = " + test.solvePostfix("2.3 49.2 + 0.27 * 9 2 / +"));
	}
}
