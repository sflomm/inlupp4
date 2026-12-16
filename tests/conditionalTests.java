package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.IllegalExpressionException;
import org.ioopm.calculator.parser.SyntaxErrorException;
import java.io.IOException;

public class conditionalTests extends testHelpers {

    private final EvaluationVisitor evaluator = new EvaluationVisitor();
    private final ReassignmentChecker checker = new ReassignmentChecker();
    private final NamedConstantChecker constantChecker = new NamedConstantChecker();

    void checkEvaluation(String input, String expected) throws IOException {
        SymbolicExpression expr = parser.parse(input);

        assertTrue(constantChecker.check(expr));
        assertTrue(checker.check(expr));
        assertEquals(expected, evaluator.evaluate(expr, env).toString());
    }

    @Test
    void testParserConditional() throws IOException {
        SymbolicExpression parsed = parser.parse("if x < y { 1 } else { 2 }");
        SymbolicExpression expected = new Conditional(
            new Variable("x"),
            "<",
            new Variable("y"),
            new Scope(new Constant(1)),
            new Scope(new Constant(2))
        );
        assertEquals(expected, parsed);
    }

    @Test
    void testTrueAndFalseBranches() throws IOException {
        checkEvaluation("(1 = x) + (2 = y) + (if x < y { 10 } else { 20 })", "13.0");
        checkEvaluation("(5 = x) + (2 = y) + (if x < y { 10 } else { 20 })", "27.0");
    }

    @Test
    void testComparisonOperators() throws IOException {
        checkEvaluation("(3 = x) + (3 = y) + (if x <= y { 1 } else { 0 })", "7.0");
        checkEvaluation("(3 = x) + (3 = y) + (if x >= y { 1 } else { 0 })", "7.0");
        checkEvaluation("(3 = x) + (3 = y) + (if x == y { 1 } else { 0 })", "7.0");
        checkEvaluation("(4 = x) + (3 = y) + (if x > y { 1 } else { 0 })", "8.0");
        checkEvaluation("(2 = x) + (3 = y) + (if x < y { 1 } else { 0 })", "6.0");
    }

    @Test
    void testScopeInsideBranches() throws IOException {
        checkEvaluation("(1 = x) + (2 = y) + (if x < y { 10 = z } else { 20 = z })", "13.0");
        checkEvaluation("z", "z");
    }

    @Test
    void testUnboundVariableInConditionThrows() throws IOException {
        SymbolicExpression expr = parser.parse("if x < y { 1 } else { 2 }");
        assertThrows(IllegalExpressionException.class,
                     () -> evaluator.evaluate(expr, env));
    }

    @Test
    void testReassignmentInEitherBranch() throws IOException {
        assertFalse(checker.check(
            parser.parse("if a < b { (1 = x) + (2 = x) } else { 0 }")));

        assertFalse(checker.check(
            parser.parse("if a < b { 0 } else { (1 = x) + (2 = x) }")));
    }

    @Test
    void testNamedConstantInEitherBranch() throws IOException {
        assertFalse(constantChecker.check(
            parser.parse("if a < b { 1 = pi } else { 0 }")));

        assertFalse(constantChecker.check(
            parser.parse("if a < b { 0 } else { 1 = pi }")));
    }

    @Test
    void testSyntaxErrors() {
        assertThrows(SyntaxErrorException.class,
                     () -> parser.parse("if x < y { 1 }"));

        assertThrows(SyntaxErrorException.class,
                     () -> parser.parse("if x = y { 1 } else { 2 }"));

        assertThrows(SyntaxErrorException.class,
                     () -> parser.parse("if x < y 1 else { 2 }"));
    }
}