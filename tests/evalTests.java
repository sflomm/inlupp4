package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;

public class evalTests extends testHelpers {

    //Helper for evaluating numerical expressions
    void checkEvaluation(double expected, SymbolicExpression expr) {
        SymbolicExpression result = evaluator.evaluate(expr, env);
        assertTrue(result instanceof Constant);
        assertEquals(expected, result.getValue());
    }
    //for other expressions
    void checkEvaluation(SymbolicExpression expected, SymbolicExpression expr) {
    SymbolicExpression result = evaluator.evaluate(expr, env);
    assertEquals(expected, result);
}

    @Test
    void testConstantEval() {
        //Positive, negative and zero
        checkEvaluation(2.0, con(2));
        checkEvaluation(-2.0, con(-2));
        checkEvaluation(0.0, con(0));
    }

    @Test
    void testNamedConstantEval() {
        //NamedConstant should evaluate into Constant
        checkEvaluation(3.14, namedconst("pi", 3.14));
    }

    @Test
    void testVariableEval() {
        //Defined variable
         evaluator.evaluate(assign(con(5), var("x")), env);
        checkEvaluation(5.0, var("x"));

        //Undefined variable
         checkEvaluation(var("y"), var("y"));
    }

    @Test
    void testBinaryEval() {
        // Basic arithmetic
        checkEvaluation(5.0, add(con(2), con(3)));
        checkEvaluation(-1.0, sub(con(2), con(3)));
        checkEvaluation(6.0, mult(con(2), con(3)));
        checkEvaluation(2.0, div(con(6), con(3)));

        //Zero operands
        checkEvaluation(0, div(con(0), con(3)));
        checkEvaluation(Double.POSITIVE_INFINITY, div(con(1), con(0)));
        checkEvaluation(Double.NEGATIVE_INFINITY, div(con(-1), con(0)));
        //Negative operands
        checkEvaluation(1.0, div(con(-2), con(-2)));
        checkEvaluation(-5.0, div(con(10), con(-2)));
        checkEvaluation(-5.0, mult(con(-5), con(1)));
        //Decimal operands
        checkEvaluation(5.0, mult(con(2.5), con(2)));
        checkEvaluation(1.25, mult(con(2.5), con(0.5)));
        checkEvaluation(0.33333333, mult(con(0.33333333), con(1)));


        //Defined variables as operands
        evaluator.evaluate(assign(con(5), var("x")), env);
        evaluator.evaluate(assign(add(con(5), var("z")), var("y")), env);
        checkEvaluation(10, add(var( "x"), con(5)));
        checkEvaluation(25, mult(var( "x"), con(5)));
        checkEvaluation(add(con(5), var("z")), var("y"));
        checkEvaluation(add(add(con(5), var("z")), con(5)), add(var("y"), con(5)));


        //Named constants as operands
        checkEvaluation(10, mult(namedconst("test", 2), con(5)));
        checkEvaluation(6, mult(namedconst("test", 2), namedconst("test2", 3)));
    }

    @Test
    void testUnaryEval() {
        checkEvaluation(0.0, sin(con(0)));
        checkEvaluation(1.0, cos(con(0)));
        checkEvaluation(0.0, log(con(1)));
        checkEvaluation(1.0, exp(con(0)));
        checkEvaluation(-2.0, neg(con(2)));

        //Negative operands
        checkEvaluation(-1.0, sin(con(3 * Math.PI / 2)));
        checkEvaluation(-1.0, sin(con(-Math.PI / 2)));
        checkEvaluation(-1.0, sin(con(-Math.PI / 2)));
        checkEvaluation(Double.NaN, log(con(-1)));


        // Named constants as operands
        checkEvaluation(1.0, log(namedconst("e", Math.E)));

        // Edge cases
        checkEvaluation(Double.NEGATIVE_INFINITY, log(con(0)));
        }

    @Test
    void testAssignmentEval() {
        // Assigning a value
        evaluator.evaluate(assign(con(2), var("x")), env);
        checkEvaluation(2.0, var("x"));

        // Reassigning a value
        evaluator.evaluate(assign(con(5), var("x")), env);
        checkEvaluation(5.0, var("x"));

        // Assigning an evaluated expression
        checkEvaluation(5.0, assign(add(con(2), con(3)), var("y")));
        checkEvaluation(5.0, var("y"));

        // Chained assignments
        checkEvaluation(7.0, assign(assign(con(7), var("a")), var("b")));
        checkEvaluation(7.0, var("a"));
        checkEvaluation(7.0, var("b"));

        // Assigning one variable to another
        evaluator.evaluate(assign(var("x"), var("z")), env);
        checkEvaluation(5.0, var("z"));
    }

    @Test
    void testNestedEval() {
        // Nested unary expressions
        checkEvaluation(2.0, neg(neg(con(2))));

        // Combined unary and binary expressions
        checkEvaluation(1.0, sin(div(con(Math.PI), con(2))));

        // Nested expressions containing variables
        checkEvaluation(3.0, assign(con(3), var("x")));
        checkEvaluation(14.0, add(con(2), mult(var("x"), con(4))));
    }

    @Test
    void testSymbolicEval() {
    // Partially evaluated expressions
        checkEvaluation(add(con(5), var("x")), 
                        add(add(con(2), con(3)), var("x")));

    // Undefined variables in unary expressions
        checkEvaluation(sin(var("x")),sin(var("x")));

    // Multiple undefined variables
        checkEvaluation(mult(var("x"), var("y")),mult(var("x"), var("y")));
    }

    @Test
    void testInvalidEval() {
        // Assignment to a named constant
        assertThrows(IllegalAssignmentException.class,
        () -> evaluator.evaluate(assign(con(5), namedconst("pi", Math.PI)), env));

        // Assignment to an invalid target
        assertThrows(IllegalAssignmentException.class,
        () -> evaluator.evaluate(assign(con(5), con(2)), env));
    }
}