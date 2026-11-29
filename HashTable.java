package src;

// Hash table
public class HashTable<T> // The generic determines the type of the values stored by the hashtable, since the values can be Integers, HashTables or Strings
{
   private final int MAX_SIZE; // Maximum size of the hash table
   private final KeyValue<T>[] hashTable; // Array of key:value pairs
   private int length; // Current size of hash table

   // Initialises hash table
   public HashTable(int MAX_SIZE)
   {
       this.MAX_SIZE = MAX_SIZE;
       hashTable = new KeyValue[MAX_SIZE];
       length = 0;
   }

   // Adds a key:value pair to the hash table
   public void add(int key, T Value)
   {
       if (length == MAX_SIZE) // If the hash table is full, throw an UnsupportedOperationException
       {
           throw new UnsupportedOperationException();
       }
       else
       {
           if (contains(key)) // Otherwise, if the key is already in the hash table, throw an IllegalArgumentException
           {
               throw new IllegalArgumentException();
           }
           else
           {
               int address = (key - 1) % MAX_SIZE;

               while (hashTable[address % MAX_SIZE] != null) // Iterates until it reaches an empty slot
               {
                   if (hashTable[address % MAX_SIZE].getIsDeleted()) // Breaks out of loop if it reaches a deleted item (empty slot)
                   {
                       break;
                   }

                   address++; // Next slot
               }

               hashTable[address % MAX_SIZE] = new KeyValue<>(key, Value);
               length++;
           }
       }
   }

   // Returns the value associated with a key
   public T item(int key)
   {
       T value = null;

       if (contains(key)) // If the hash table contains the key,
       {
           int address = (key - 1) % MAX_SIZE;

           while (hashTable[address % MAX_SIZE] != null) // Iterates until it reaches an empty slot
           {
               if (hashTable[address % MAX_SIZE].getKey() == key && !hashTable[address % MAX_SIZE].getIsDeleted()) // If the keys match and the item is not deleted,
               {
                   value = hashTable[address % MAX_SIZE].getValue(); // Get the value of the item
                   break;
               }
               address++; // Next slot
           }
       }
       else // If the hash table does not contain the key, throw an IllegalArgumentException
       {
           throw new IllegalArgumentException();
       }

       return value;
   }

   // Checks if the hash table contains the key
   public boolean contains(int key)
   {
       boolean containsKey = false;
       int address = (key - 1) % MAX_SIZE;

       if (hashTable[address] != null) // If the address is not empty,
       {
           int start = address; // Start at the address

           while (start < address + MAX_SIZE) // Iterates through the hash table
           {
               if (hashTable[start % MAX_SIZE] != null) // If the address is not empty,
               {
                   // If the keys match and the item is not deleted, the hash table contains the item
                   if (hashTable[start % MAX_SIZE].getKey() == key && !hashTable[start % MAX_SIZE].getIsDeleted())
                   {
                       containsKey = true;
                       break;
                   }
               }
               start++;
           }
       }
       return containsKey;
   }

   @Override
   // Converts hash table into string format
   public String toString()
   {
       String string = "{";

       for (KeyValue<T> keyValue : hashTable) // For each item in the hash table,
       {
           if (keyValue != null) // If the address is not empty,
           {
               string += keyValue.toString(); // Concatenate to string
           }
       }
       return string + "}\n";
   }

   // Converts hashtable to an array
   public KeyValue<T>[] asArray()
   {
       KeyValue<T>[] arrayCopy = new KeyValue[MAX_SIZE];
       int elements = 0;

       int address = 0;
       while (address < MAX_SIZE) // Iterates through entire hash table
       {
           if (hashTable[address] != null) // If the address is not an empty slot,
           {
               arrayCopy[address] = hashTable[address]; // Add item to the array copy
               elements++;
           }
           address++;
       }

       KeyValue<T>[] elementArray = new KeyValue[elements]; // Array of all elements

       address = 0;
       for (KeyValue<T> node: arrayCopy) // For each item in the array copy
       {
           if (node != null) // If the item is not an empty slot
           {
               elementArray[address] = node; // Add element to the array
               address++;
           }
       }
       return elementArray; // Array without empty spaces
   }

   // Deletes all elements from hashtable
   public void empty()
   {
       if (length != 0) // If the hash table is not empty,
       {
           int address = 0;

           while (address < MAX_SIZE) // Iterates through entire hash table and deletes all elements
           {
               hashTable[address].setDeleted();
               address++;
           }
           length = 0;
       }
   }
}
