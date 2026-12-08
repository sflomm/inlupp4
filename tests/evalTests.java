package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;

public class evalTests extends testHelpers {

    //FIXME: Helper for evaluating numerical expressions
    void checkEvaluation(double expected, SymbolicExpression expr) {
        SymbolicExpression result = expr.eval(env);
        assertTrue(result instanceof Constant);
        assertEquals(expected, result.getValue(), 1e-10);
    }

    @Test
    void testConstantEval() {
        //FIXME: Positive, negative and zero
        checkEvaluation(2.0, con(2));
        checkEvaluation(-2.0, con(-2));
        checkEvaluation(0.0, con(0));
    }

    @Test
    void testNamedConstantEval() {
        //FIXME: NamedConstant should evaluate into Constant
        checkEvaluation(3.14, namedconst("pi", 3.14));
    }

    @Test
    void testVariableEval() {
        //FIXME: Defined variable
        assign(con(5), var("x")).eval(env);
        checkEvaluation(5.0, var("x"));

        //FIXME: Undefined variable
        assertEquals(var("y"), var("y").eval(env));
    }

    @Test
    void testBinaryEval() {
        // Basic arithmetic
        checkEvaluation(5.0, add(con(2), con(3)));
        checkEvaluation(-1.0, sub(con(2), con(3)));
        checkEvaluation(6.0, mult(con(2), con(3)));
        checkEvaluation(2.0, div(con(6), con(3)));

        //FIXME: Zero operands

        //FIXME: Negative operands

        //FIXME: Decimal operands

        //FIXME: Defined variables as operands

        //FIXME: Named constants as operands
    }

    @Test
    void testUnaryEval() {
        checkEvaluation(0.0, sin(con(0)));
        checkEvaluation(1.0, cos(con(0)));
        checkEvaluation(0.0, log(con(1)));
        checkEvaluation(1.0, exp(con(0)));
        checkEvaluation(-2.0, neg(con(2)));

        //FIXME: Negative operands

        //FIXME: Defined variables as operands

        //FIXME: Named constants as operands
    }

    @Test
    void testAssignmentEval() {
        //FIXME: Assigning a value
        assign(con(2), var("x")).eval(env);
        checkEvaluation(2.0, var("x"));

        //FIXME: Reassigning a value
        assign(con(5), var("x")).eval(env);
        checkEvaluation(5.0, var("x"));

        //FIXME: Assigning an evaluated expression

        //FIXME: Chained assignments

        //FIXME: Assigning one variable to another
    }

    @Test
    void testNestedEval() {
        checkEvaluation(14.0,
            add(con(2), mult(con(3), con(4))));

        checkEvaluation(20.0,
            mult(add(con(2), con(3)), con(4)));

        //FIXME: Nested unary expressions

        //FIXME: Combined unary and binary expressions

        //FIXME: Nested expressions containing variables
    }

    @Test
    void testSymbolicEval() {
        // Expression containing an undefined variable
        assertEquals(
            add(var("x"), con(2)),
            add(var("x"), con(2)).eval(env)
        );

        //FIXME: Partially evaluable expressions

        //FIXME: Undefined variables in unary expressions

        //FIXME: Multiple undefined variables
    }

    @Test
    void testInvalidEval() {
        // Evaluating commands
        assertThrows(RuntimeException.class,
            () -> Quit.instance().eval(env));

        assertThrows(RuntimeException.class,
            () -> Clear.instance().eval(env));

        assertThrows(RuntimeException.class,
            () -> Vars.instance().eval(env));

        //FIXME: Division by zero

        //FIXME: Logarithm of zero

        //FIXME: Logarithm of a negative number

        //FIXME: Assignment to a named constant

        //FIXME: Assignment to an invalid target
    }
}