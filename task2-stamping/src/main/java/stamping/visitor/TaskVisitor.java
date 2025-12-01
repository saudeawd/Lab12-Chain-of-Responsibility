package stamping.visitor;

import stamping.api.Task;
import stamping.api.Signature;
import stamping.api.Group;

public interface TaskVisitor<T> {
    void visit(Task<T> task);
    void visit(Signature<T> signature);
    void visit(Group<T> group);
}
