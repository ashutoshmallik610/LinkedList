package com.builtin;

import java.util.LinkedList;

public class BuiltInExample {
    public static void main(String[] args) {
        LinkedList<String> taskQueue = new LinkedList<>();

        // 1. Standard insertions
        taskQueue.add("Task 2");
        taskQueue.add("Task 3");

        // 2. Head/Tail insertions (Highly efficient in a Doubly Linked List)
        taskQueue.addFirst("Task 1"); // Inserts at the very beginning
        taskQueue.addLast("Task 4");  // Inserts at the very end

        System.out.println("Initial Queue: " + taskQueue); 
        // Output: [Task 1, Task 2, Task 3, Task 4]

        // 3. Accessing elements
        String firstTask = taskQueue.getFirst();
        String lastTask = taskQueue.getLast();
        System.out.println("First: " + firstTask + ", Last: " + lastTask);

        // 4. Removing elements from specific positions
        taskQueue.removeFirst(); // Removes "Task 1"
        taskQueue.removeLast();  // Removes "Task 4"
        taskQueue.remove("Task 3"); // Removes by value name

        System.out.println("Final Queue: " + taskQueue); 
        // Output: [Task 2]
    }
}
