//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class -
//Lab  -

import java.util.Stack;
import java.util.Scanner;
import static java.lang.System.*;

public class ExpressionSolver
{
   /** Returns the result of applying the given operator 
       to the given operands. Only addition, subtraction,
       multiplication and division are supported.
       
       @throws UnsupportedOperationException if op isn't 
               a supported operator.
   **/
   private static double calc(double one, double two, String op) {
      return switch (op) {
         case "+" -> one + two;
         case "-" -> one - two;
         case "*" -> one * two;
         case "/" -> {
            if (two == 0) throw new ArithmeticException("Cannot divide by zero");
            yield one / two;
         }
         default -> throw new IllegalArgumentException("Unknown operator: " + op);
      };
   }

   /*** Postfix Evaluator ***/   
   public static double solvePostfix(String expression) {
      Stack<Double> post = new Stack<>();
      Scanner scan = new Scanner(expression);
      while (scan.hasNext()) {
         while (scan.hasNextDouble()) {
            post.push(scan.nextDouble());
         }
         double two = post.pop();
         double one = post.pop();
         double calculations = calc(one, two, scan.next());
         post.push(calculations);
      }
      
      
      return post.pop();
   } 
        
   /*** Prefix Evaluator ***/   
   public static double solvePrefix(String expression) {
   
      return 0.0;
   }   
   
   //This catches both kinds of exceptions
   //that parseDouble might throw.
   public static boolean isNumber(String symbol) {
      try {
         Double.parseDouble(symbol);
         return true;
      }
      catch (NullPointerException | NumberFormatException e) {
         return false;
      }
   }
   
}