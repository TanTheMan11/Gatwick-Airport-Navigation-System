package src;

// Key:value pair
public class KeyValue<T> // The generic determines the type of the value, since it could be an Integer or a HashTable
{
   private final int key; // Key
   private final T value; // Value
   private boolean isDeleted; // Deleted state
   private KeyValue<T> previous; // Previous node, used in priority queue
   private KeyValue<T> next; // Next node, used in priority queue
   private int precedingNode; // Preceding node, used in finding the shortest path

   // Initialises key:value pair
   public KeyValue(int key, T value)
   {
       this.key = key;
       this.value = value;
       isDeleted = false;
 }

   // Initialises element in priority queue
   public KeyValue(int key, T value, KeyValue<T> previous, KeyValue<T> next, int precedingNode)
   {
       this.key = key;
       this.value = value;
       isDeleted = false;
       this.previous = previous;
       this.next = next;
       this.precedingNode = precedingNode;
   }

   // Returns key
   public int getKey()
   {
       return key;
   }

   // Returns value
   public T getValue()
   {
       return value;
   }

   // Returns deleted state
   public boolean getIsDeleted()
   {
       return isDeleted;
   }

   // Deletes element
   public void setDeleted()
   {
       this.isDeleted = true;
   }

   @Override
   // Converts element to string format
   public String toString()
   {
       return key + " : " + value + ", " + precedingNode + "; ";
   }

   // Returns previous node
   public KeyValue<T> getPrevious()
   {
       return previous;
   }

   // Sets new node as previous node
   public void setPrevious(KeyValue<T> previous)
   {
       this.previous = previous;
   }

   // Returns next node
   public KeyValue<T> getNext()
   {
       return next;
   }

   // Sets new node as next node
   public void setNext(KeyValue<T> next)
   {
       this.next = next;
   }

   // Returns preceding node
   public int getPrecedingNode()
   {
       return precedingNode;
   }
}
