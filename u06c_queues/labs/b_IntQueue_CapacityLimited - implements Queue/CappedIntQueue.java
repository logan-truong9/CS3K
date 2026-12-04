import java.util.Arrays;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Queue;
import java.util.NoSuchElementException;

// AbstractCollection provides default implementation for:  isEmpty, contains, containsAll, 
// remove, removeAll, retainAll, clear, toArray, and toString.
public class CappedIntQueue extends AbstractCollection<Integer> 
                            implements Queue<Integer>
{
   private Integer[] myQueue;
   int size = 0;
   
   // No-arg constructor should use a default size of 16.
   public CappedIntQueue() {
      myQueue = new Integer[16];
   }
   
   public CappedIntQueue(int size) {
      myQueue = new Integer[size];
   }
   
   // Returns the number of elements, not the capacity.
   public int size() {
      return size;
   }

   public boolean offer(Integer item) { 
      if (size + 1 <= myQueue.length) {
         ++size;
         myQueue[size] = item;
         return true;
      }
      return false;
   }

   public Integer poll() {
      Integer[] queue = myQueue;
      Integer item = myQueue[0];
      for (int i = 1; i < myQueue.length; ++i) {
         myQueue[i - 1] = myQueue[i];
   }

   public Integer peek() {
      return myQueue[0];
   }
   
   // This should call offer() and throw an exception when offer returns false.
   public boolean add(Integer item) {
      if (offer(item)) {
         return true;
      }
      throw new IllegalArgumentException("there is not enough room in myQueue");
   }

   // This should call poll() and throw an exception when offer returns null.
   public Integer remove() {
      return null;
   }

   // This should call peek() and throw an exception when offer returns null.
   public Integer element() {
      return null;
   }

   public boolean isEmpty() {
      return false;
   }
   
   // Loop thru array and store null everywhere.
   public void clear() {
   } 
   
   public String toString() {
      return Arrays.toString(myQueue);
   }

   public Iterator<Integer> iterator() {
      return null;
   }
    
   class IntQueueIterator implements Iterator<Integer> {
      private int currentIndex = 0;
   
       // prevent creating a synthetic constructor
      IntQueueIterator() { }
   
      @Override
      public boolean hasNext() {
         return false;
      }
   
      @Override
      public Integer next() {
         return null;
      }
   
      @Override
      public void remove() {
         throw new UnsupportedOperationException("Remove operation is not supported.");
      }
   }
}