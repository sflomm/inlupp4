package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.IllegalExpressionException;
import org.ioopm.calculator.parser.SyntaxErrorException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class functionTests extends testHelpers {
    private final EvaluationVisitor evaluator = new EvaluationVisitor();
    private final ReassignmentChecker checker = new ReassignmentChecker();
    private final NamedConstantChecker constantChecker = new NamedConstantChecker();

    @Test
    void testParserFunctionCall() throws IOException {
        SymbolicExpression parsed = parser.parse("function max() if x < y {y} else {x} end");
        SymbolicExpression expected = new FunctionCall(
            "max",
            new ArrayList<>(List.of(new Constant(5), new Constant(7)))
        );
        assertEquals(expected, parsed);
    }
}