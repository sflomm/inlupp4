package tests;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.ReassignmentChecker;

public class ReassignmentCheckerTests extends testHelpers{
    final ReassignmentChecker checker = new ReassignmentChecker();
    @Test
    void testValidExpressions() {
        assertTrue(checker.check(assign(add(con(0),
                                            con(1)), var("x"))));
        assertTrue(checker.check(assign(assign(add(namedconst("pi", Math.PI), con(4)), var("x"))
                                                                                                    , var("z"))));
        assertTrue(checker.check(assign(add(var("x"), var("y")), var("z"))));
    }
    @Test
    void testInvalidAssignment(){
        assertFalse(checker.check(assign(assign(con(2), var("x")), var("x")))); // 2 = x = x
        assertFalse(checker.check(add(assign(con(3), var("x")), assign(con(3), var("x"))))); // (3 = x) + (3 = x)
        assertFalse(checker.check(add(assign(con(3), var("x")), assign(con(3), var("x"))))); // (3 = x) + (3 = x)

    }
}