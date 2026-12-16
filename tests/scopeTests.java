package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.SyntaxErrorException;
import java.io.IOException;

public class scopeTests extends testHelpers {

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
    void testParserScope() throws IOException {
        assertEquals(new Scope(add(con(2), con(3))),
                     parser.parse("{2 + 3}"));
    }

    @Test
    void testScopeToString() {
        assertEquals("{2.0 + 3.0}",
                     new Scope(add(con(2), con(3))).toString());
    }

    @Test
    void testOneScope() throws IOException {
        checkEvaluation("{2 + 3}", "5.0");
    }

    @Test
    void testMultipleScopes() throws IOException {
        checkEvaluation("{1 = x} + {1 = x}", "2.0");
    }

    @Test
    void testTwoScopesOneAssign() throws IOException {
        checkEvaluation("{1 = x} + {x}", "1.0 + x");
    }

    @Test
    void testNestedScopes() throws IOException {
        checkEvaluation("{{1 = x} = x}", "1.0");
    }

    @Test
    void testShadowing() throws IOException {
        checkEvaluation("{(2 = x) + {1 = x}}", "3.0");
    }

    @Test
    void testNestedLookup() throws IOException {
        checkEvaluation("(1 = x) + {(2 + x = x) + {3 + x = x}}", "10.0");
    }

    @Test
    void testGlobalScope() throws IOException {
        checkEvaluation("{{1 = x} = x} = y", "1.0");
        checkEvaluation("x", "x");
        checkEvaluation("y", "1.0");
    }

    @Test
    void testReassignmentInScope() throws IOException {
        assertFalse(checker.check(
            parser.parse("{(1 = x) + (2 = x)}")));
    }

    @Test
    void testNamedConstantInScope() throws IOException {
        assertFalse(constantChecker.check(
            parser.parse("{1 = pi}")));
    }

    @Test
    void testMissingBracket() {
        assertThrows(SyntaxErrorException.class,
                     () -> parser.parse("{2 + 3"));

        assertThrows(SyntaxErrorException.class,
                     () -> parser.parse("2 + 3}"));
    }
}