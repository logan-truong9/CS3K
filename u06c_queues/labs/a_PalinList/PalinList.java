import java.util.Deque;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;

public class PalinList {
   // Use a queue and stack to determine whether the string
   // represents a palindrome.
   public static boolean isPalin(String list) {
      Stack<String> stack = new Stack<>();
      Queue<String> queue = new LinkedList<>();
      String[] l = list.split(" ");
      for (int i = 0; i < l.length; ++i) {
         stack.add(l[i]);
         queue.add(l[i]);
      }
      while (!queue.isEmpty()) {
         if (!stack.pop().equals(queue.poll())) {
            return false;
         }
      }
      return true;
   }
   
   /* Once you've implemented isPalin using a stack and queue,
    * try to do so using just a stack. Then try using a deque.
    */
}