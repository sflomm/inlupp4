package org.ioopm.calculator.ast;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;

public class ScopeEnvironment extends Environment {
    private final HashMap<String, FunctionDeclaration> declaredFunctions;
    private final Deque<Environment> environments;

    public ScopeEnvironment(Environment env) {
        this.declaredFunctions = new HashMap<String, FunctionDeclaration>();
        this.environments = new ArrayDeque<Environment>();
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
    public FunctionDeclaration getFunction(String identifier){
        return this.declaredFunctions.get(identifier);
    }
    
    public void addFunction(FunctionDeclaration newFunction){
        this.declaredFunctions.put(newFunction.getName(), newFunction);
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