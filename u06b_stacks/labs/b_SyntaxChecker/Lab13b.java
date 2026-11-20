//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class -
//Lab  -

import java.util.Stack;
import static java.lang.System.*;

public class Lab13b
{
	public static void main ( String[] args )
	{
		//add test cases
      SyntaxChecker test = new SyntaxChecker("(abc(*def)");
      out.println(test + "\n");	
      
      SyntaxChecker test1 = new SyntaxChecker("[{}]");
      out.println(test1 + "\n");		
      
      SyntaxChecker test2 = new SyntaxChecker("[");
      out.println(test2 + "\n");		
      
      SyntaxChecker test3 = new SyntaxChecker("[{<()>}]");
      out.println(test3 + "\n");		
      
      SyntaxChecker test4 = new SyntaxChecker("{<html[value=4]*(12)>{$x}}");
      out.println(test4 + "\n");		
      
      SyntaxChecker test5 = new SyntaxChecker("[one]<two>{three}(four)");
      out.println(test5 + "\n");		
      
      SyntaxChecker test6 = new SyntaxChecker("car(cdr(a)(b)))");
      out.println(test6 + "\n");		
      
      SyntaxChecker test7 = new SyntaxChecker("car(cdr(a)(b))");
      out.println(test7 + "\n");			
	}
}