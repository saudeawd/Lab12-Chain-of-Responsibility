package stamping.visitor;

import stamping.api.*;

public class StampingVisitor<T> implements TaskVisitor<T> {
    private final String groupId;
    private final long timestamp;
    
    public StampingVisitor(String groupId) {
        this.groupId = groupId;
        this.timestamp = System.currentTimeMillis();
    }
    
    @Override
    public void visit(Task<T> task) {
        task.setHeader("stamped-by", "StampingVisitor");
        task.setHeader("stamped-at", timestamp);
    }
    
    @Override
    public void visit(Signature<T> signature) {
        visit((Task<T>) signature);
        signature.setHeader("group-id", groupId);
        signature.setHeader("task-type", "signature");
        signature.setHeader("task-uuid", signature.getUuid());
    }
    
    @Override
    public void visit(Group<T> group) {
        visit((Task<T>) group);
        group.setHeader("group-id", group.getGroupUuid());
        group.setHeader("task-type", "group");
        group.setHeader("subtasks-count", group.getTasks().size());
        
        // Stamp all subtasks
        for (Task<T> task : group.getTasks()) {
            task.accept(this);
        }
    }
}
