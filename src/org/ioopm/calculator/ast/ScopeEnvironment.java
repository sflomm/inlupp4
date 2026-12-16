package org.ioopm.calculator.ast;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class ScopeEnvironment extends Environment {

    private final Deque<Environment> environments;

    public ScopeEnvironment(Environment env) {
        this.environments = new ArrayDeque<>();
        this.environments.addLast(env);
    }

    @Override
    public SymbolicExpression get(Object key) {
        Iterator<Environment> it = environments.descendingIterator();

        while (it.hasNext()) {
            Environment env = it.next();

            if (env.containsKey(key)) {
                return env.get(key);
            }
        }

        return null;
    }

    @Override
    public SymbolicExpression put(Variable key, SymbolicExpression value) {
        return environments.getLast().put(key, value);
    }

    public void pushEnvironment() {
        environments.addLast(new Environment());
    }

    public void popEnvironment() {
        if (environments.size() > 1) {
            environments.removeLast();
        }
    }
}