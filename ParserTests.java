import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Disabled;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;

public class ParserTests {
    static CalculatorParser parser;
    static Environment env;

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

   void checkEval(SymbolicExpression actual, double expected) {
    assertEquals((actual), expected);
   }

    @BeforeAll
    public static void initParser() {
        parser = new CalculatorParser();
    }

    @BeforeEach 
    public void initEnviroment() {
       env = new Environment();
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

    @Test
    void testConstant() throws IOException {
        runTest(con(42.0));
        runTest(con(0.0));
        runTest(con(3.14159));
        runTest(neg(con(3.14159)));  
    }

    @Test
    void testVariable() throws IOException {
        runTest(var("x"));
        runTest(var("xyz"));
        runTest(var("aVeryLongVariableNameThatNeverSeemsToEnd"));
    }

    @Test
    void testAddition() throws IOException {
        testBinary(ParserTests::add);
    }

    @Test 
    void testSubtraction() throws IOException {
        testBinary(ParserTests::sub);
    }

    @Test
    void testParentheses() throws IOException {
        assertEquals(parse("(1)"), new Constant(1.0));
        assertEquals(parse("((1))"), new Constant(1.0));
        assertEquals(parse("(((1)))"), new Constant(1.0));
        assertEquals(parse("(((1 + 2) + 3) + 4)"),
                     add(add(add(con(1), con(2)), con(3)), con(4)));
        assertEquals(parse("(1 + (2 + (3 + 4)))"),
                     add(con(1), add(con(2), add(con(3), con(4)))));
        assertThrows(SyntaxErrorException.class, () -> {parse("(1 + ");});
    }

    @Test 
    void testMultiplicaiton() throws IOException {
        testBinary(ParserTests::mult);
    }

    @Test 
    void testDivision() throws IOException {
        testBinary(ParserTests::div);
    }

    @Test
    void testNeg() throws IOException {
        testUnary(ParserTests::neg);
    }

    @Test 
    void testSin() throws IOException {
        testUnary(ParserTests::sin);
    }

    @Test
    void testCos() throws IOException {
        testUnary(ParserTests::cos);
    }

    @Test 
    void testLog() throws IOException {
        testUnary(ParserTests::log);

    }

    @Test 
    void testExp() throws IOException {
        testUnary(ParserTests::exp);

    }

    @Test
    void testgetValue() throws IOException { //Constant och namedConstant supplierar ett val
        //Unary functions that uses retrieves floats
        checkEval(new Constant(1.0), 1);
        checkEval(add(con(1), con(2)), 3);
        checkEval(sub(con(3), con(2)), 1);
        checkEval(mult(con(3), con(2)), 6);
        checkEval(div(con(3), con(2)), 1.5);
        checkEval(log(con(1)), 0);
        checkEval(neg(con(2)), -2); 
        checkEval(exp(con(1)), Math.E);
        //Special cases that do not supply floats
        assertEquals(var("test").eval(env).getName(), "test");

    




    }
    

}