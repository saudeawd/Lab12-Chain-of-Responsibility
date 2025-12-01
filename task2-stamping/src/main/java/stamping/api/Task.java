package stamping.api;

import stamping.visitor.TaskVisitor;
import java.util.Map;
import java.util.HashMap;
import java.util.UUID;

public abstract class Task<T> {
    private String uuid;
    private Map<String, Object> headers;
    private boolean frozen = false;
    
    public abstract void apply(T arg);
    
    public void freeze() {
        if (!frozen) {
            this.uuid = UUID.randomUUID().toString();
            this.frozen = true;
        }
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setHeader(String key, Object value) {
        if (headers == null) {
            headers = new HashMap<>();
        }
        headers.put(key, value);
    }
    
    public Object getHeader(String key) {
        return headers != null ? headers.get(key) : null;
    }
    
    public Map<String, Object> getHeaders() {
        return headers != null ? new HashMap<>(headers) : new HashMap<>();
    }
    
    public boolean isFrozen() {
        return frozen;
    }
    
    public abstract void accept(TaskVisitor<T> visitor);
}
