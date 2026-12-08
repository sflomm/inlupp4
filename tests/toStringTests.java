package tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.Clear;
import org.ioopm.calculator.ast.NamedConstant;
import org.ioopm.calculator.ast.Quit;
import org.ioopm.calculator.ast.Vars;

public class toStringTests extends testHelpers {

    //should return correct evaluations for all toString ovverrides
    //behaviorial, should check how different expresison evelulate given aspects like
    //priority, paranthesis left to right etc..
    @Test
    void testtoStringPriority() { 
        //valid cases should remove paranthesis when appriopiate
        //nested binary operations that require paranthesis
        assertEquals(sub(mult(con(2), con(3)), sub(con(3), con(3))).toString(), "2.0 * 3.0 - (3.0 - 3.0)");
        assertEquals(div(sub(con(2), con(3)), con(3)).toString(), "(2.0 - 3.0) / 3.0");
        assertEquals(log(add(con(2), neg(con(3)))).toString(), "log(2.0 + -(3.0))");
        assertEquals(exp(sub(add(con(2), exp(con(3))), sin(cos(var("string"))))).toString(), 
                                                            "exp(2.0 + exp(3.0) - sin(cos(string)))"); 
        assertEquals("2.0 * (3.0 + 4.0)",
                    mult(con(2), add(con(3), con(4))).toString());
        assertEquals("2.0 / (3.0 - 4.0)",
                    div(con(2), sub(con(3), con(4))).toString());                                            
        //nested binary operations without paranthesis
        assertEquals(sub(add(con(2), mult(con(2), var("x"))), con(3)).toString(), 
                                                    "2.0 + 2.0 * x - 3.0");
        assertEquals(sub(add(con(2), con(3)), con(4)).toString(), "2.0 + 3.0 - 4.0");
        assertEquals(div(mult(con(2), con(3)), con(4)).toString(), "2.0 * 3.0 / 4.0");
        assertEquals(assign(con(2), var("string")).toString(), "2.0 = string");
        assertEquals("2.0 / (3.0 / 4.0)",
                    div(con(2), div(con(3), con(4))).toString());
    }

    @Test
    void testtoString() {
    assertEquals("2.0", con(2).toString());
    assertEquals("string", var("string").toString());
    assertEquals("pi", new NamedConstant("pi", 3.14).toString());
    checkinvalidtoString(Quit.instance());
    checkinvalidtoString(Clear.instance());
    checkinvalidtoString(Vars.instance());
}   
}