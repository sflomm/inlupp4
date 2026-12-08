package tests;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.Quit;
import org.ioopm.calculator.ast.Vars;
import org.ioopm.calculator.ast.Clear;

public class IsConstantTest extends testHelpers {

    @Test
    void testIsConstant() {
        //valid cases
        assertTrue(con(2).isConstant());

        //invalid cases
        assertFalse(var("2").isConstant());
        assertFalse(add(con(2), con(3)).isConstant());
        assertFalse(sub(con(2), con(3)).isConstant());
        assertFalse(mult(con(2), con(3)).isConstant());
        assertFalse(div(con(2), con(3)).isConstant());
        assertFalse(log(con(2)).isConstant());
        assertFalse(neg(con(2)).isConstant());
        assertFalse(exp(con(2)).isConstant());
        assertFalse(Quit.instance().isConstant());
        assertFalse(Vars.instance().isConstant());
        assertFalse(Clear.instance().isConstant());
    }
}