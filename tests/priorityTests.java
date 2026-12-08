package tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.Quit;
import org.ioopm.calculator.ast.Vars;
import org.ioopm.calculator.ast.Clear;

public class priorityTests extends testHelpers {

    //behaviorial -> is it evaulating correctly
    //does getPriority() work as intended when called on classes (nested or unnested)
    //priorities are:
    //addition, subtraction 1 #
    //mult and div 2 #
    //neg,sin,cos,log, exp 3 #
    //var, const, namedconst 4

    @Test
    void testgetPriority() { //Implemented in Constant, used by other classes
        //valid cases
        assertEquals(add(con(2), con(3)).getPriority(), 1);
        assertEquals(sub(con(2), con(3)).getPriority(), 1);
        assertEquals(mult(con(2), con(3)).getPriority(), 2);
        assertEquals(div(con(2), con(3)).getPriority(), 2);
        assertEquals(neg(con(2)).getPriority(), 3);
        assertEquals(sin(con(2)).getPriority(), 3);
        assertEquals(cos(con(2)).getPriority(), 3);
        assertEquals(exp(con(2)).getPriority(), 3);
        assertEquals(log(con(2)).getPriority(), 3);
        assertEquals(con(2).getPriority(), 4);
        assertEquals(var("2").getPriority(), 4);
        assertEquals(namedconst("pseduo pi", 3.14).getPriority(), 4);

        //invalid cases
        //called on other classes
        assertEquals(Quit.instance().getPriority(), 0);
        assertEquals(Clear.instance().getPriority(), 0);
        assertEquals(Vars.instance().getPriority(), 0);
        assertEquals(assign(con(2), var("string")).getPriority(), 0);
    }
    @Test
    void testNestedPriority() { // should return the outer most priority
        assertEquals(2, mult(add(con(2), con(3)), con(4)).getPriority());
        assertEquals(1, add(con(2), mult(con(3), con(4))).getPriority());
}
}