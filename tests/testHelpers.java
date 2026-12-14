package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.CalculatorParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Disabled;

public abstract class testHelpers {

    @BeforeAll
    public static void initParser() {
        parser = new CalculatorParser();
    }

    @BeforeEach 
    public void initEnviroment() {
       env = new Environment();
    }

    static CalculatorParser parser;
    static Environment env;
    static EvaluationVisitor evaluator = new EvaluationVisitor();

    public interface UnaryOperation {
        SymbolicExpression apply(SymbolicExpression e);
    }

    public interface BinaryOperation {
        SymbolicExpression apply(SymbolicExpression lhs, SymbolicExpression rhs);
    }

    void testUnary(UnaryOperation op) throws IOException {
    runTest(op.apply(con(42.0)));
    runTest(op.apply(con(0.0)));
    runTest(op.apply(var("y")));
    runTest(op.apply(op.apply(con(3.14159))));
    runTest(op.apply(op.apply(neg(con(3.14159)))));
    runTest(op.apply(neg(con(5))));
    runTest(op.apply(op.apply(con(3.14159))));
    runTest(op.apply(op.apply(op.apply(con(3.14159)))));
}
   void testBinary(BinaryOperation op) throws IOException {
        runTest(op.apply(con(1), con(2)));
        runTest(op.apply(var("x"), con(2.0)));
        runTest(op.apply(op.apply(con(1.0), con(2.0)),
                    op.apply(var("Three"), var("Four"))));
   }

   void checkinvalidValue(SymbolicExpression e) {
    assertThrows(RuntimeException.class, () -> e.getValue());
}

  void checkinvalidName(SymbolicExpression e) {
    assertThrows(RuntimeException.class, () -> e.getName());
}

void checkinvalidtoString(SymbolicExpression e) {
    assertThrows(RuntimeException.class, () -> e.toString());
}

void checkinvalidEval(SymbolicExpression e) {
    assertThrows(RuntimeException.class, () -> evaluator.evaluate(e, env));
}

   static SymbolicExpression parse(String input) throws IOException {
        return parser.parse(input);
    }

    static void runTest(SymbolicExpression e) throws IOException {
        String input = e.toString();
        SymbolicExpression result = parse(input);
        assertEquals(e, result);
    }

    static SymbolicExpression con(double d) {
        return new Constant(d);
    }

    static SymbolicExpression var(String s) {
        return new Variable(s);
    }

    static SymbolicExpression add(SymbolicExpression l, SymbolicExpression r) {
        return new Addition(l, r);
    }

    static SymbolicExpression sub(SymbolicExpression l, SymbolicExpression r) {
        return new Subtraction(l, r);
    }

    static SymbolicExpression div(SymbolicExpression l, SymbolicExpression r) {
        return new Division(l, r);
    }

    static SymbolicExpression mult(SymbolicExpression l, SymbolicExpression r) {
        return new Multiplication(l, r);
    }

    static SymbolicExpression neg(SymbolicExpression e) {
        return new Negation(e);
    }

    static SymbolicExpression sin(SymbolicExpression e) {
        return new Sin(e);
    }   

    static SymbolicExpression cos(SymbolicExpression e) {
        return new Cos(e);
    }   

    static SymbolicExpression log(SymbolicExpression e) {
        return new Log(e);
    }   

    static SymbolicExpression exp(SymbolicExpression e) {
        return new Exp(e);
    }   

    static SymbolicExpression assign(SymbolicExpression lhs,
                                     SymbolicExpression rhs)
    {
        return new Assignment(lhs, rhs);
    }

    static SymbolicExpression namedconst(String identifier, 
                                         double value)
    {
    return new NamedConstant(identifier, value);
    }


}