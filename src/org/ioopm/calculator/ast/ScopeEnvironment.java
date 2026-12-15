import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class ScopeEnvironment {
    private final Deque<Environment> environments;
    public ScopeEnvironment(Environment env) {
        this.environments = new ArrayDeque<Environment>();
        }

    @Override 
    SymbolicExpression get() {
            Iterator<Environment> it = environments.descendingIterator();
            Environment current 
            return null;
    }

    if (environments.contains(var)) {
        return environments.get(var);
    }
}
return null;
    }

    @Override 
    void put(Scope scope) {
        return;
    }

    void push() {
        return;
    }

    void pop() {
        return;
    }

    
}