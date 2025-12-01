package stamping.api;

import stamping.visitor.TaskVisitor;
import stamping.visitor.StampingVisitor;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Group<T> extends Task<T> {
    private String groupUuid;
    private List<Task<T>> tasks;
    
    public Group<T> addTask(Task<T> task) {
        if (tasks == null) {
            tasks = new ArrayList<>();
        }
        tasks.add(task);
        return this;
    }
    
    public List<Task<T>> getTasks() {
        return tasks != null ? new ArrayList<>(tasks) : new ArrayList<>();
    }
    
    public String getGroupUuid() {
        return groupUuid;
    }
    
    @Override
    public void freeze() {
        super.freeze();
        groupUuid = UUID.randomUUID().toString();
        
        if (tasks != null) {
            for (Task<T> task : tasks) {
                task.freeze();
            }
        }
    }
    
    @Override
    public void apply(T arg) {
        freeze();
        StampingVisitor<T> stamper = new StampingVisitor<>(groupUuid);
        this.accept(stamper);

        if (tasks != null) {
            for (Task<T> task : tasks) {
                task.apply(arg);
            }
        }
    }
    
    @Override
    public void accept(TaskVisitor<T> visitor) {
        visitor.visit(this);
    }
}
