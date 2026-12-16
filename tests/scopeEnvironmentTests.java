package tests;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.Environment;
import org.ioopm.calculator.ast.ScopeEnvironment;
import org.ioopm.calculator.ast.Variable;

public class scopeEnvironmentTests extends testHelpers {

    private ScopeEnvironment scope;
    private static Variable x;
    private static Variable y;

    @BeforeAll
    static void initVariables() {
        x = new Variable("x");
        y = new Variable("y");
    }

    @BeforeEach
    void initScopeEnvironment() {
        this.scope = new ScopeEnvironment(env);
    }

    @Test
    void testenvLookup() {
        
        env.put(x, con(1));
        assertEquals(con(1), scope.get(x));
    }

    @Test
    void testLocalAssignment() {
        
        
        scope.pushEnvironment();
        scope.put(x, con(2));
        assertEquals(con(2), scope.get(x));
        assertNull(env.get(x));
    }

    @Test
    void testOuterLookup() {
        
        
        env.put(x, con(1));
        scope.pushEnvironment();
        assertEquals(con(1), scope.get(x));
    }

    @Test
    void testShadowing() {
        
        
        env.put(x, con(1));
        scope.pushEnvironment();
        scope.put(x, con(2));
        assertEquals(con(2), scope.get(x));
        assertEquals(con(1), env.get(x));
    }

    @Test
    void testPopEnvironment() {
        
        scope.pushEnvironment();
        scope.put(x, con(2));
        scope.popEnvironment();
        assertNull(scope.get(x));
    }

    @Test
    void testNestedEnvironments() {
        
        
        scope.put(x, con(1));
        scope.pushEnvironment();

        scope.put(x, con(2));
        scope.pushEnvironment();

        scope.put(x, con(3));
        assertEquals(con(3), scope.get(x));

        scope.popEnvironment();
        assertEquals(con(2), scope.get(x));

        scope.popEnvironment();
        assertEquals(con(1), scope.get(x));
    }

    @Test
    void testNonDestructiveLookup() {
        ScopeEnvironment scope = new ScopeEnvironment(new Environment());

        scope.put(x, con(1));
        scope.pushEnvironment();
        scope.put(y, con(2));

        assertEquals(con(1), scope.get(x));
        assertEquals(con(1), scope.get(x));
        assertEquals(con(2), scope.get(y));
    }

    @Test
    void testMissingVariable() {
        ScopeEnvironment scope = new ScopeEnvironment(new Environment());
        

        assertNull(scope.get(x));
    }
}