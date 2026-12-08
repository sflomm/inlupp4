package tests;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

public class equalsTests extends testHelpers {
    //equals is used by Binary, Constant, NamedConstant, Unary and Variable
    @Test
    void testBinaryEquals() {  
    //object is instance of Binary, same operands, same operators
    assertTrue(add(con(1), con(2)).equals(add(con(1), con(2)))); 
    assertTrue(sub(con(1), con(2)).equals(sub(con(1), con(2)))); 
    assertTrue(mult(con(1), con(2)).equals(mult(con(1), con(2)))); 
    assertTrue(div(con(1), con(2)).equals(div(con(1), con(2)))); 
    assertTrue(assign(con(2), var("x")).equals(assign(con(2), var("x"))));
    //nested version (checks AST correctness)
     assertTrue(mult(add(con(1), con(2)), con(2)).equals(
                                           mult(add(con(1), con(2)), con(2)))); 

    //should be able to take strings, this is checked at the operands eval() method
    assertTrue(sub(var("string"), con(2)).equals(sub(var("string"), con(2))));

    //object is of instance of Binary, different operands, same operators
     assertFalse(div(con(1), con(2)).equals(mult(con(1), con(2))));
     assertFalse(div(con(1), con(2)).equals(add(con(1), con(2))));
     assertFalse(div(con(1), con(2)).equals(sub(con(1), con(2))));
     //reversed operand order
     assertFalse(sub(con(1), con(2)).equals(
            sub(con(2), con(1))));
     assertFalse(assign(con(2), con(3)).equals(
                                  assign(con(3), con(2))));

     //object is of instance of Binary, same operands, different operators
     assertFalse(sub(con(1), con(2)).equals(sub(con(5), con(2))));
     assertFalse(sub(con(1), con(2)).equals(sub(var("string"), con(2))));
     //reversed operand order
     assertFalse(sub(con(1), con(2)).equals
                (sub(con(1), con(3))));
    // assignment uses no subexpresssions

     // object is not instance of Binary
     assertFalse(div(con(1), con(2)).equals(log(con(2))));
     assertFalse(div(con(1), con(2)).equals(sin(con(2))));
     assertFalse(div(con(1), con(2)).equals(con(2)));
     assertFalse(div(con(1), con(2)).equals(null));
    }

    @Test
    void testUnaryEquals() {
    //same operator and operand and class Unary
    assertTrue(sin(con(2)).equals(sin(con(2))));
    assertTrue(cos(con(2)).equals(cos(con(2))));
    assertTrue(log(con(2)).equals(log(con(2))));
    assertTrue(neg(con(2)).equals(neg(con(2))));
    assertTrue(exp(con(2)).equals(exp(con(2))));

    //different operand, same operator, class Unary
    assertFalse(sin(con(2)).equals(cos(con(2))));
    assertFalse(sin(con(2)).equals(log(con(2))));
    assertFalse(sin(con(2)).equals(neg(con(2))));
    assertFalse(sin(con(2)).equals(exp(con(2))));

    //same operand, different operator, class Unary
    assertFalse(sin(con(2)).equals(sin(con(5))));
    assertFalse(cos(con(2)).equals(cos(var("string"))));
    assertFalse(log(con(2)).equals(log(null)));

    //Non unary class
    assertFalse(sin(con(2)).equals(con(5)));
    assertFalse(cos(con(2)).equals(var("string")));
    assertFalse(log(con(2)).equals(mult(con(2), con(3))));
    }

    @Test
    void testVarEquals() {
    //same identifier
     assertTrue(var("string").equals(var("string")));
     assertTrue(var("newString").equals(var("newString")));

    //different identifer
    assertFalse(var("string").equals(var("different string")));

    //different class
    assertFalse(var("string").equals(con(2)));
    assertFalse(var("string").equals(log(con(3))));
    assertFalse(var("string").equals(sin(con(3))));
    assertFalse(var("string").equals(cos(con(3))));
    }

    @Test
    void testConEquals() {
    //same identifier
     assertTrue(con(2).equals(con(2)));
     assertTrue(con(3).equals(con(3)));

    //different identifer
    assertFalse(con(2).equals(con(3)));

    //different class
    assertFalse(con(2).equals(sin(null)));
    assertFalse(con(2).equals(log(null)));
    assertFalse(con(2).equals(sin(null)));
    assertFalse(con(2).equals(cos(null)));
    }

    @Test
    void testNamedConEquals() {
    // same identifier and value
    assertTrue(namedconst("pi", 3.14).equals(
               namedconst("pi", 3.14)));

    // different identifier, same value
    assertFalse(namedconst("pi", 3.14).equals(
                namedconst("x", 3.14)));

    // same identifier, different value
    assertFalse(namedconst("pi", 3.14).equals(
                namedconst("pi", 2.0)));

    // different class
    assertFalse(namedconst("pi", 3.14).equals(con(3.14)));
    assertFalse(namedconst("pi", 3.14).equals(var("pi")));

    // null
    assertFalse(namedconst("pi", 3.14).equals((Object) null));
}
}
