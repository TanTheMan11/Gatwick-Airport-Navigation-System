package src;

// Graph
public class Graph
{
   private final int MAX_SIZE; // Number of nodes
   private final HashTable<HashTable<Double>> adjacencyList; // Adjacency list is a hash table of hash tables
   private final HashTable<Integer> path; // Hashtable that stores node:precedingNode pairs

   // Initialises graph
   public Graph(int MAX_SIZE)
   {
       this.MAX_SIZE = MAX_SIZE;
       adjacencyList = new HashTable<>(MAX_SIZE);
       path = new HashTable<>(MAX_SIZE);
   }

   // Adds an edge between two nodes
   public void add(int sourceNode, int destinationNode, double weight)
   {
       if (adjacencyList.contains(sourceNode)) // If the list contains the source node,
       {
           adjacencyList.item(sourceNode).add(destinationNode, weight); // Add the destinationNode:weight pair to the node list
       }
       else // If the list does not contain the source node,
       {
           HashTable<Double> nodeList = new HashTable<>(MAX_SIZE); // Create a new node list for the source node
           nodeList.add(destinationNode, weight); // Add the destinationNode:weight pair to the node list
           adjacencyList.add(sourceNode, nodeList); // Add the sourceNode:nodeList pair to the adjacency list
       }
   }

   // Returns the nodes in order of traversal of the shortest path
   public int[] path(int startNode, int endNode)
   {
       /*
       If the function pathLength() is called before the function path() or vice versa, the hashtable path becomes full.
       The hashtable path must be emptied at the beginning of both functions to prevent an error.
        */
       path.empty();
       pathLength(startNode, endNode);

       // Nodes are pushed onto a stack to reverse order of traversal
       Stack stack = new Stack(MAX_SIZE);
       int current = path.item(endNode); // Preceding node starting from the end

       while (current != -1) // While the starting node is not reached,
       {
           stack.push(current);
           current = path.item(current); // Backtrack through the preceding nodes
       }

       int[] pathNodes = new int[MAX_SIZE];
       int address = 0;

       while (!stack.isEmpty()) // While the stack is not empty,
       {
           pathNodes[address] = (stack.pop()); // Pop the nodes, reversing the order
           address++;
       }
       pathNodes[address] = endNode;
       return pathNodes;
   }

   // Returns length of the shortest path between two nodes
   public double pathLength(int startNode, int endNode)
   {
       path.empty();
       HashTable<Double> visitedList = new HashTable<>(MAX_SIZE); // Hashtable of visited nodes
       PriorityQueue priorityQueue = new PriorityQueue(); // Nodes in priority queue are sorted by current distance from the initial node

       priorityQueue.add(new KeyValue<>(startNode, 0.0), -1); // Initial node is added to the priority queue

       // For every other node, add the node to the priority queue with a temporary value of infinity
       for (KeyValue<HashTable<Double>> node: adjacencyList.asArray())
       {
           if (node.getKey() != startNode) // Add every node except the start node, which has already been added
           {
               priorityQueue.add(new KeyValue<>(node.getKey(), Double.POSITIVE_INFINITY), -1);
           }
       }
       while (!priorityQueue.isEmpty()) // While the priority queue is not empty,
       {
           KeyValue<Double> currentNode = priorityQueue.pop(); // Dequeue current node
           visitedList.add(currentNode.getKey(), currentNode.getValue()); // Add current node to visited list
           path.add(currentNode.getKey(), currentNode.getPrecedingNode()); //  Add currentNode:precedingNode pair to path

           // For each neighbour of the current node
           for (KeyValue<Double> node: adjacencyList.item(currentNode.getKey()).asArray())
           {
               if (!visitedList.contains(node.getKey())) // If the node is unvisited,
               {
                   double newDistance = currentNode.getValue() + node.getValue(); // Calculate new distance at neighbour by adding cost to distance at current node

                   if (newDistance < priorityQueue.item(node.getKey())) // If the new distance is less than the current distance at neighbour,
                   {
                       // Remove and add the node with the new distance and preceding node (rearranges queue)
                       priorityQueue.remove(node.getKey());
                       priorityQueue.add(new KeyValue<>(node.getKey(), newDistance), currentNode.getKey());
                   }
               }
           }
       }
       return visitedList.item(endNode); // Return distance at the end node
   }

   @Override
   // Converts the graph into a String format
   public String toString()
   {
       return adjacencyList.toString();
   }
}
