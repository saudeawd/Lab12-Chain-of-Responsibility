package stamping;

import stamping.api.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

class GroupTest {

    @Test
    void testGroupAddTask() {
        Group<String> group = new Group<>();
        Signature<String> task = new Signature<>(s -> {});
        
        group.addTask(task);
        
        List<Task<String>> tasks = group.getTasks();
        assertEquals(1, tasks.size());
        assertSame(task, tasks.get(0));
    }

    @Test
    void testGroupChaining() {
        Group<Integer> group = new Group<>();
        
        group.addTask(new Signature<>(x -> {}))
             .addTask(new Signature<>(x -> {}))
             .addTask(new Signature<>(x -> {}));
        
        assertEquals(3, group.getTasks().size());
    }

    @Test
    void testGroupFreezePropagates() {
        Signature<Integer> task1 = new Signature<>(x -> {});
        Signature<Integer> task2 = new Signature<>(x -> {});
        
        Group<Integer> group = new Group<>();
        group.addTask(task1).addTask(task2);
        
        assertFalse(task1.isFrozen());
        assertFalse(task2.isFrozen());
        
        group.freeze();
        
        assertTrue(task1.isFrozen());
        assertTrue(task2.isFrozen());
        assertNotNull(group.getGroupUuid());
    }

    @Test
    void testGroupApplyExecutesAllTasks() {
        AtomicInteger counter = new AtomicInteger(0);
        
        Group<Integer> group = new Group<>();
        group.addTask(new Signature<>(x -> counter.incrementAndGet()))
             .addTask(new Signature<>(x -> counter.addAndGet(2)))
             .addTask(new Signature<>(x -> counter.addAndGet(3)));
        
        group.apply(5);
        
        assertEquals(6, counter.get()); // 1 + 2 + 3
    }
}
