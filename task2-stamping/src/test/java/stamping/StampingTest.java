package stamping;

import stamping.api.*;
import stamping.visitor.StampingVisitor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

class StampingTest {

    @Test
    void testSignatureStamping() {
        Signature<Integer> signature = new Signature<>(x -> {});
        signature.freeze();
        
        StampingVisitor<Integer> visitor = new StampingVisitor<>("test-group");
        signature.accept(visitor);
        
        assertNotNull(signature.getHeader("group-id"));
        assertEquals("test-group", signature.getHeader("group-id"));
        assertEquals("signature", signature.getHeader("task-type"));
        assertNotNull(signature.getUuid());
    }

    @Test
    void testGroupStamping() {
        Group<Integer> group = new Group<>();
        group.addTask(new Signature<>(x -> {}))
             .addTask(new Signature<>(x -> {}));
        
        group.freeze();
        
        StampingVisitor<Integer> visitor = new StampingVisitor<>(group.getGroupUuid());
        group.accept(visitor);
        
        assertEquals("group", group.getHeader("task-type"));
        assertEquals(2, group.getHeader("subtasks-count"));
        
        List<Task<Integer>> tasks = group.getTasks();
        for (Task<Integer> task : tasks) {
            assertNotNull(task.getHeader("group-id"));
        }
    }

    @Test
    void testGroupApplyAutomaticallyStamps() {
        AtomicInteger executionCount = new AtomicInteger(0);
        
        Group<Integer> group = new Group<>();
        group.addTask(new Signature<>(x -> executionCount.incrementAndGet()))
             .addTask(new Signature<>(x -> executionCount.incrementAndGet()));
        
        group.apply(42);
        
        assertEquals(2, executionCount.get());
        assertNotNull(group.getHeader("task-type"));

        for (Task<Integer> task : group.getTasks()) {
            assertNotNull(task.getHeader("group-id"));
            assertEquals(group.getGroupUuid(), task.getHeader("group-id"));
        }
    }

    @Test
    void testNestedGroupStamping() {
        Group<Integer> innerGroup = new Group<>();
        innerGroup.addTask(new Signature<>(x -> {}))
                  .addTask(new Signature<>(x -> {}));
        
        Group<Integer> outerGroup = new Group<>();
        outerGroup.addTask(innerGroup)
                  .addTask(new Signature<>(x -> {}));
        
        outerGroup.apply(100);
        assertNotNull(outerGroup.getHeader("group-id"));
        Task<Integer> inner = outerGroup.getTasks().get(0);
        assertTrue(inner instanceof Group);
        assertNotNull(inner.getHeader("group-id"));
        for (Task<Integer> task : outerGroup.getTasks()) {
            if (task instanceof Group) {
                Group<Integer> g = (Group<Integer>) task;
                for (Task<Integer> subtask : g.getTasks()) {
                    assertNotNull(subtask.getHeader("group-id"));
                }
            }
        }
    }

    @Test
    void testTaskFreeze() {
        Signature<String> task = new Signature<>(s -> {});
        
        assertFalse(task.isFrozen());
        task.freeze();
        assertTrue(task.isFrozen());
        assertNotNull(task.getUuid());
    }

    @Test
    void testHeadersIsolation() {
        Signature<Integer> task1 = new Signature<>(x -> {});
        Signature<Integer> task2 = new Signature<>(x -> {});
        
        task1.setHeader("custom", "value1");
        task2.setHeader("custom", "value2");
        
        assertEquals("value1", task1.getHeader("custom"));
        assertEquals("value2", task2.getHeader("custom"));
    }
}
