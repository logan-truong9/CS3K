//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class -
//Lab  -

import java.util.Stack;
import static java.lang.System.*;
import java.util.Map;
import java.util.TreeMap;
import java.util.Objects;

public class SyntaxChecker
{
	private String exp;

	public SyntaxChecker()
	{
      setExpression("");
	}

	public SyntaxChecker(String s)
	{
      setExpression(s);
	}
	
	public void setExpression(String s)
	{
      exp = s;
	}

	public boolean checkExpression()
	{
      //You can change this to a stack of Strings if you prefer.
      Map<String, String> sym = new TreeMap<>();
      sym.put("{", "}");
      sym.put("[", "]");
      sym.put("(", ")");
      
   	Stack<String> symbols = new Stack<>();
      String[] e = exp.split("");
      int i = 0;
      boolean what = false;
      String word = exp; 
      while (i < exp.length()) {
         
         if (sym.containsKey(e[i])) {
            symbols.push(e[i]);
            
         }
         else if (sym.containsValue(e[i])) {
            if (!symbols.isEmpty()) {
               symbols.pop();
               for (Map.Entry<String, String> entry : sym.entrySet()) {
                  if (!Objects.equals(entry.getValue(), e[i])) {
                     break;
                  }
               }
            }
         }
         
         ++i;
         word = exp.substring(i, exp.length());   
      }     
      if (!symbols.isEmpty()) {
         what = false;
      }
      else {
         what = true;
      }
		return what;
	}

	//write a toString method
   public String toString() {
      if (checkExpression()) {
         return exp + " is correct.";
      }
      return exp + " is incorrect.";
   }
}