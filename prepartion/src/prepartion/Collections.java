//// HashSet Example
//Set<String> hashSet = new HashSet<>();
//hashSet.add("Apple");
//hashSet.add("Banana");
//hashSet.add("Apple"); // Duplicate, won't be added
//System.out.println(hashSet); // Output: [Apple, Banana]
//// LinkedHashSet Example
//Set<String> linkedHashSet = new LinkedHashSet<>();
//linkedHashSet.add("One");
//linkedHashSet.add("Two");
//linkedHashSet.add("Three");
//System.out.println(linkedHashSet); // Maintains insertion order
//// TreeSet Example
//Set<Integer> treeSet = new TreeSet<>();
//treeSet.add(42);
//treeSet.add(15);
//treeSet.add(89);
//System.out.println(treeSet); // Output: [15, 42, 89] - Sorted order
//// TreeSet Operations
//treeSet.remove(42);
//System.out.println(treeSet.contains(15)); // true
//System.out.println(treeSet.first()); // 15
//System.out.println(treeSet.last()); // 89
//Queue Examples
//// LinkedList as Queue
//Queue<String> queue = new LinkedList<>();
//queue.add("A");
//queue.add("B");
//queue.add("C");
//System.out.println(queue); // Output: [A, B, C]
//System.out.println(queue.poll()); // Removes and returns A
//System.out.println(queue.peek()); // Returns B
//// PriorityQueue Example
//PriorityQueue<Integer> pq = new PriorityQueue<>();
//pq.add(30);
//pq.add(10);
//pq.add(20);
//System.out.println(pq); // Output: [10, 30, 20] - Heap order
//System.out.println(pq.poll()); // Removes and returns 10
//System.out.println(pq.peek()); // Returns 20
// List<String> fruits = new ArrayList<>();
// fruits.add("Apple");
// fruits.add("Banana");
// fruits.add("Cherry");
// System.out.println(fruits); // [Apple, Banana, Cherry]
// List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
// for (int num : numbers) { System.out.println(num); }
// Set Examples
// Set<String> colors = new HashSet<>();
// colors.add("Red");
// colors.add("Green");
// colors.add("Red"); // Duplicate, won't be added
// System.out.println(colors); // [Red, Green]
// Set<Integer> sortedSet = new TreeSet<>();
// sortedSet.add(5); sortedSet.add(2); sortedSet.add(8);
// System.out.println(sortedSet); // [2, 5, 8]
// Map Examples
// Map<String, Integer> scores = new HashMap<>();
// scores.put("Alice", 90);
// scores.put("Bob", 85);
// System.out.println(scores.get("Alice")); // 90
// for (String key : scores.keySet()) {
//  System.out.println(key + ": " + scores.get(key));
// }
//Queue Examples
// Queue<String> queue = new LinkedList<>();
// queue.add("Task1");
// queue.add("Task2");
// System.out.println(queue.poll()); // Task1
// System.out.println(queue.peek()); // Task2
// Collections Utility Methods
// List<Integer> nums = Arrays.asList(3, 1, 4, 1, 5);
// Collections.sort(nums);
// Collections.reverse(nums);
// int max = Collections.max(nums);
// int freq = Collections.frequency(nums, 1)
