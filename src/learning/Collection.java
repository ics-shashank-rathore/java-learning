package learning;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 
 */
public class Collection {
	public static void main(String[] args) {

//		writing();
		threadSafe();
	}

	public static void writing() 
	{
		// List - Contigous memory allocation (Fast insertion , Fast look up by index)
		List<Number>	list = new ArrayList<>(List.of(12, 10, 23, 45));
		list.add(46);
		System.out.println(list.getFirst());
		System.out.println(list.getLast());

		// LinkedList - Scattered memory (Fast insertion at the end, Slow look up)
		LinkedList<Number> linkList = new LinkedList<>();
		linkList.add(0, 5); 
	}

	//Reading List (e.g., ArrayList), Set (e.g., HashSet), Map (e.g., HashMap)
	public static void reading() 
	{


	}

	// Filtering List, Set, Stream API (works with any collection)
	public static void filtering() 
	{

	}

	// Sorting	List, TreeSet, TreeMap
	public static void sorting() 
	{

	}

	// Order - List, Queue, LinkedHashSet, LinkedHashMap
	public static void order() 
	{
		Map<String, Integer> map = new ConcurrentHashMap<>();

		map.put("apple", 1);
		map.put("banana", 2);

		map.computeIfAbsent("orange", key -> 3);

		map.forEach((k, v) -> System.out.println(k + ": " + v));
	}

	public static void removeIf()
	{
		List<Integer> list = new ArrayList<>(List.of(12, 10, 23, 45));
		list.removeIf((n) -> n == 10);
	}


	public static void nonthreadsafeCollectionToThreadSafe()
	{
		// Non thread safe 
		List<Integer> list = new ArrayList<>(List.of(12, 10, 23, 45));
		
		list.add(25);
		list.add(26);

		
		//
		/**
		 * 1st way
		 *  
		 *  list.removeIf(s -> s == 25);
		 *  
		 * 2nd way - Read / Not Write
		 *  CopyOnWriteArrayList  -> no need of manual syncchorined block
		 *                        -> Every add(), remove() or set() creates a new copy of the internal array and updates the reference.
                                  -> All readers (threads) read from the current snapshot of the array (thanks to the volatile guarantee).
		 *    
		 */
		
		// You're not iterating while modifying. [Iterator has next : Fail-Safe (Iterator works on a clone or snapshot)]
		// Fail fast
		for (Integer s : list) {
		    if (s == 12) {
		        list.remove(s); // ✅ No exception, safe
		    }
		}
		
	}
	
	
	public static void threadSafe()
	{
		// High reads, low writes	CopyOnWriteArrayList, ConcurrentHashMap
		// High writes + reads	ConcurrentHashMap, ConcurrentLinkedQueue [No consistent, modification safe other thread wont use same data]
		
		
		//	Use CopyOnWriteArrayList?
			//	Thread-safe reads	✅ Yes
		   //	No iterator errors	✅ Yes
			//	Guaranteed fresh data every time	❌ No
			//	Read-mostly workloads	✅ Best choice
			//	Write-heavy workloads	❌ Avoid (copies are expensive)
				
		//List<Integer> list = new ArrayList<>();
		List<Integer> list = new CopyOnWriteArrayList();

        // Writer thread: adds elements
        Thread writer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
            	 try {
                     Thread.sleep(150); // simulate slower reading
                     list.add(i);
                 } catch (InterruptedException e) {
                     Thread.currentThread().interrupt();
                 }
               
            }
        });
        writer.start();
        
        // Reader thread: reads elements
        for (int t = 1; t <= 3; t++) {
            int threadId = t;
            Thread reader = new Thread(() -> {
                for (int i = 0; i < 10; i++) {
                	int listIterator = i;
                	
                	// ConcurrentModificationException
                	list.removeIf(val-> (threadId == 1 && listIterator == 3));
                    System.out.println("Reader-" + threadId + " reads: " + list);
                    try {
                        Thread.sleep(150); // simulate slower reading
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
            reader.start();
        }

        
		
	}

	/***
	 * Fastest Insertion & Lookup (unordered):
	 * HashMap, HashSet

	 * Fastest with Order Maintained:
	 *  * ArrayList 
	 *  * LinkedHashMap, LinkedHashSet
	 *  
	 *  Maintains Order:
	 *    ArrayList, LinkedList, LinkedHashMap, LinkedHashSet
	 */

}

// removeIf
// SynchronizedList 
// CopyOnWriteArrayList: thread-safe, good for reads
//ConcurrentHashMap
// Working of Hashmap, collision and balance treee
// Working of concureent hasmap

