package tests;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.parser.SyntaxErrorException;

public class ParserTests extends testHelpers {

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
    void testParentheses() throws IOException {
        assertEquals(parse("(1)"), con(1.0));
        assertEquals(parse("((1))"), con(1.0));
        assertEquals(parse("(((1)))"), con(1.0));
        assertEquals(parse("(((1 + 2) + 3) + 4)"),
                     add(add(add(con(1), con(2)), con(3)), con(4)));
        assertEquals(parse("(1 + (2 + (3 + 4)))"),
                     add(con(1), add(con(2), add(con(3), con(4)))));
        assertThrows(SyntaxErrorException.class, () -> {parse("(1 + ");});
    }

    @Test
    void testPrecedence() throws IOException {
    assertEquals(add(con(2), mult(con(3), con(4))),
                 parse("2 + 3 * 4"));

    assertEquals(sub(sub(con(2), con(3)), con(4)),
                 parse("2 - 3 - 4"));
    
    assertEquals(mult(add(con(2), con(3)), con(4)),
                 parse("(2 + 3) * 4"));
    
    // Unary precedence over multiplication
    assertEquals(mult(neg(con(2)), con(3)),
             parse("-2 * 3"));

    // Unary operations and nested expressions
    assertEquals(add(sin(con(2)), mult(cos(con(3)), con(4))),
             parse("sin(2) + cos(3) * 4"));

    assertEquals(div(log(con(2)), exp(con(3))),
             parse("log(2) / exp(3)"));

    // Assignment has the lowest precedence
    assertEquals(assign(add(con(2), mult(con(3), con(4))), var("x")),
             parse("2 + 3 * 4 = x"));
    }

    @Test
    void testCornerCases() throws IOException {
    assertEquals(neg(neg(neg(var("x")))),
                 parse("- - - x"));
    }

    @Test
    void testInvalidSyntax() {
    assertThrows(SyntaxErrorException.class, () -> parse(""));
    assertThrows(SyntaxErrorException.class, () -> parse("2 +"));
    assertThrows(SyntaxErrorException.class, () -> parse("2 * / 3"));
    assertThrows(SyntaxErrorException.class, () -> parse("(2 + 3"));

    }





    

}