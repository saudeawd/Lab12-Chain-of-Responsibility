package stamping.api;

import stamping.visitor.TaskVisitor;
import java.util.function.Consumer;

public class Signature<T> extends Task<T> {
    private final Consumer<T> consumer;
    
    public Signature(Consumer<T> consumer) {
        this.consumer = consumer;
    }
    
    @Override
    public void apply(T arg) {
        freeze();
        consumer.accept(arg);
    }
    
    @Override
    public void accept(TaskVisitor<T> visitor) {
        visitor.visit(this);
    }
    
    public Consumer<T> getConsumer() {
        return consumer;
    }
}
