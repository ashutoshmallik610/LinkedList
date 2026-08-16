package com.allmethod.linkedlist;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        // 1. Initialization
        LinkedList<String> queue = new LinkedList<>();

        // 2.Appends elements 
        queue.add("Bob");
        queue.add("Charlie");
        System.out.println("After initial add: " + queue); // [Bob, Charlie]

        // 3.Inserts an element at the very beginning
        queue.addFirst("Alice");
        System.out.println("After addFirst: " + queue); // [Alice, Bob, Charlie]

        // 4. Explicitly appends to the end
        queue.addLast("David");
        System.out.println("After addLast: " + queue); // [Alice, Bob, Charlie, David]

        // 5. add(int index, E element) - Inserts at a specific index
        queue.add(2, "Alex");
        System.out.println("After inserting Alex at index 2: " + queue); // [Alice, Bob, Alex, Charlie, David]

        // 6. getFirst() - Retrieves the first element without removing it
        System.out.println("First element: " + queue.getFirst()); // Alice

        // 7. getLast() - Retrieves the last element without removing it
        System.out.println("Last element: " + queue.getLast()); // David

        // 8. get(int index) - Fetches an item by skipping through nodes
        System.out.println("Element at index 3: " + queue.get(3)); // Charlie

        // 9. peek() - Safely looks at the first element (returns null if empty)
        System.out.println("Peek first item: " + queue.peek()); // Alice

        // 10. poll() - Retrieves and removes the first element (returns null if empty)
        String served = queue.poll();
        System.out.println("Polled (served): " + served); // Alice
        System.out.println("List after poll: " + queue); // [Bob, Alex, Charlie, David]

        // 11. removeFirst() - Throws an exception if empty, otherwise removes first
        queue.removeFirst();
        System.out.println("After removeFirst: " + queue); // [Alex, Charlie, David]

        // 12. removeLast() - Throws an exception if empty, otherwise removes last
        queue.removeLast();
        System.out.println("After removeLast: " + queue); // [Alex, Charlie]

        // 13. contains(Object o) - Checks if an item is present
        System.out.println("Contains 'Charlie'?: " + queue.contains("Charlie")); // true

        // 14. size() - Gets total node count
        System.out.println("Current total items: " + queue.size()); // 2

        // 15. clear() - Cuts all pointer connections to empty memory
        queue.clear();
        System.out.println("After clear(): " + queue); // []
    }
}
