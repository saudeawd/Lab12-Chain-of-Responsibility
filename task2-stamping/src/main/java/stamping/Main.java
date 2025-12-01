package stamping;

import stamping.api.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testing Stamping API ===");
        
        AtomicInteger counter = new AtomicInteger(0);
        Group<Integer> nestedGroup = new Group<>();
        nestedGroup.addTask(new StampedTask<>(x -> {
            System.out.println("Nested Task 1: " + x);
            counter.incrementAndGet();
        })).addTask(new StampedTask<>(x -> {
            System.out.println("Nested Task 2: " + (x * x));
            counter.incrementAndGet();
        }));

        Group<Integer> group = new Group<>();
        group.addTask(nestedGroup)
             .addTask(new StampedTask<>(x -> {
                 System.out.println("Main Task: " + (x * x * x));
                 counter.incrementAndGet();
             }));
        
        System.out.println("\n=== Before applying ===");
        printTaskInfo(group, 0);
        
        System.out.println("\n=== Applying with value 10 ===");
        group.apply(10);
        
        System.out.println("\n=== After applying ===");
        printTaskInfo(group, 0);
        
        System.out.println("\nTotal tasks executed: " + counter.get());
    }
    
    private static void printTaskInfo(Task<?> task, int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "Task UUID: " + task.getUuid());
        System.out.println(indent + "Headers: " + task.getHeaders());
        
        if (task instanceof Group) {
            Group<?> group = (Group<?>) task;
            for (Task<?> subtask : group.getTasks()) {
                System.out.println(indent + "--- Subtask ---");
                printTaskInfo(subtask, depth + 1);
            }
        }
    }
}
