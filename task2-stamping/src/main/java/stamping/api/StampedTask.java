package stamping.api;

import java.util.function.Consumer;

public class StampedTask<T> extends Signature<T> {
    public StampedTask(Consumer<T> consumer) {
        super(consumer);
    }
    
    @Override
    public void apply(T arg) {
        freeze();
        System.out.println("Executing StampedTask [" + getUuid() + "]");
        System.out.println("Headers: " + getHeaders());
        super.getConsumer().accept(arg);
    }
}
