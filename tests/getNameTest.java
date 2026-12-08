package tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;


public class getNameTest extends testHelpers {
    @Test
    void testgetName() { //assignment, exp, log, 
        //valid cases
        assertEquals(add(con(2), con(3)).getName(), "+");
        assertEquals(sub(con(2), con(3)).getName(), "-");
        assertEquals(mult(con(2), con(3)).getName(), "*");
        assertEquals(div(con(2), con(3)).getName(), "/");
        assertEquals(neg(con(2)).getName(), "-");
        assertEquals(exp(con(2)).getName(), "exp");
        assertEquals(log(con(2)).getName(), "log");
        assertEquals(sin(con(2)).getName(), "sin");
        assertEquals(cos(con(2)).getName(), "cos");
        assertEquals(sin(con(2)).getName(), "sin");
        assertEquals(assign(con(2), con(2)).getName(), "=");

        //invalid cases -> should throw runtime errors
        checkinvalidName(con(2));
        checkinvalidName(var("2"));
        checkinvalidName(namedconst("string", 1));
    }
}