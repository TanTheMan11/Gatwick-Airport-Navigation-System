package src;

// Priority queue
public class PriorityQueue
{
   private KeyValue<Double> front; // Front element
   private int length = 0; // Current size of the queue

   public boolean isEmpty()
   {//Return if the queue is empty

       return length == 0;
   }

   public KeyValue<Double> pop()
   {//Remove the 1st element from the queue and reorganise the queue
       //Throw an error if the queue is empty

       KeyValue<Double> popped;

       if (isEmpty()) // If the queue is empty, throw an error
     {
           throw new UnsupportedOperationException();
       }
       else // Otherwise pop the front element and set the next element as front
       {
           popped = front;
           front = front.getNext();

           if (front != null)
           {
               front.setPrevious(null);
           }
           length--;
           return popped;
       }
   }

   public void add(KeyValue<Double> node, int precedingNode)
   {//Insert the item into the correct position in the linked list
       // Throw an error if the index is invalid

       KeyValue<Double> newElement;
       KeyValue<Double> current = front;
       boolean added = false;

       // If the queue is not empty
       if (front != null)
       {
           // If the priority value is less than the priority value of the front element, add element to the front
           if (node.getValue() < current.getValue())
           {
               newElement = new KeyValue<>(node.getKey(), node.getValue(), null, current, precedingNode);
               current.setPrevious(newElement);
               front = newElement;
           }
           else // Else iterate through queue until you reach the end
           {
               while (current.getNext() != null) // While the end of the queue is not reached,
               {
                   if (node.getValue() >= current.getValue()) // If the value of the new node is greater than or equal to the value of the current node,
                   {
                       current = current.getNext(); // Go to next element
                   }
                   else // If value is less than the value of the element, add new element before the element and break
                   {
                       newElement = new KeyValue<>(node.getKey(), node.getValue(), current.getPrevious(), current, precedingNode);
                       current.getPrevious().setNext(newElement);
                       current.setPrevious(newElement);
                       added = true;
                       break;
                   }
               }
               if (!added) // If the element has not been added by the end of the queue
               {
                   if (node.getValue() >= current.getValue()) // If value is greater than the value of the last element, add new element to the end of the queue
                   {
                       newElement = new KeyValue<>(node.getKey(), node.getValue(), current, null, precedingNode);
                       current.setNext(newElement);
                   }
                   else // Else add new element before the last element
                   {
                       newElement = new KeyValue<>(node.getKey(), node.getValue(), current.getPrevious(), current, precedingNode);
                       current.getPrevious().setNext(newElement);
                       current.setPrevious(newElement);
                   }
               }
           }
       }
       else // If the queue is empty, add the front of the queue
       {
           front = new KeyValue<>(node.getKey(), node.getValue(), null, null, precedingNode);
       }
       length++;
   }

   // Returns the item associated with a key
   public double item(int key)
   {
       KeyValue<Double> current = front;

       while (current.getKey() != key) // While the keys do not match,
       {
           current = current.getNext(); // Go to next element
       }
       return current.getValue();
   }

   public void remove(int key)
   {//Remove the first element that has a matching value, and reorganise the queue
       //Throw an error if the value is not present

       KeyValue<Double> current = front;

       while (current.getKey() != key) // While the keys do not match,
       {
           current = current.getNext(); // Go to next element
       }
       if (current == front) // If the current element is at the front,
       {
           if (current.getNext() != null) // If there is more than one element in the queue,
           {
               current.getNext().setPrevious(null); // The next node points to null
           }
           front = current.getNext();
       }
       else
       {
           if (current.getPrevious() != null) // If the previous node is not null,
           {
               current.getPrevious().setNext(current.getNext()); // The previous node points to the next node of the current node
           }
           if (current.getNext() != null) // If the next node is not null,
           {
               current.getNext().setPrevious(current.getPrevious()); // The next node points to the previous node of the current node
           }
       }
       length--;
   }
}
