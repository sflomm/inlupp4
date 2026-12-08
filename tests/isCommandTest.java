    
package tests;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.Quit;
import org.ioopm.calculator.ast. Vars;
import org.ioopm.calculator.ast. Clear;
    public class isCommandTest extends testHelpers {
    @Test
    void testisCommand() {
        //valid cases
        assertTrue(Quit.instance().isCommand());
        assertTrue(Vars.instance().isCommand());
        assertTrue(Clear.instance().isCommand());
        //invalid cases
        assertFalse(var("2").isCommand());
        assertFalse(add(con(2), con(3)).isCommand());
        assertFalse(sub(con(2), con(3)).isCommand());
        assertFalse(mult(con(2), con(3)).isCommand());
        assertFalse(div(con(2), con(3)).isCommand());
        assertFalse(log(con(2)).isCommand());
        assertFalse(neg(con(2)).isCommand());
        assertFalse(exp(con(2)).isCommand());
        assertFalse(con(2).isCommand());

    }
    }