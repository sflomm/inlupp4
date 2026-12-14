package tests;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.NamedConstantChecker;

public class NamedConstantCheckerTests extends testHelpers {
 final NamedConstantChecker checker = new NamedConstantChecker();

 @Test
  void testValidExpressions() {
assertTrue(checker.check(add(con(2), con(3))));
assertTrue(checker.check(assign(con(3), var("x"))));
    // 2 + random
assertTrue(checker.check(add(con(2), 
                             namedconst("random", 1))));
  }
@Test
void testInvalidAssignment() {
    // 3.2 = pi
    assertFalse(checker.check(assign(con(3.2), 
                                     namedconst("pi", 3.14))));

    // (3.2 = pi) + (42 = L)
    assertFalse(checker.check(add(assign(con(3.2), 
                                         namedconst("pi", 3.14)),
                                  assign(con(42), 
                                         namedconst("L", 42)))));

    // sin(3 = pi)
    assertFalse(checker.check(sin(assign(con(3),
                                         namedconst("pi", 3.14)))));

    // (3 = x) + (4 = pi)
    assertFalse(checker.check(add(assign(con(3), 
                                         var("x")),
                                  assign(con(4), 
                                         namedconst("pi", 3.14)))));
}
}