package tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;



public class getValueTest extends testHelpers {

  @Test
    void testgetValue() { //Constant och namedConstant supplierar ett val
        //valid cases - Constants
         assertEquals(con(2).getValue(), 2);
         assertEquals(con(-2).getValue(), -2);
         assertEquals(con(0).getValue(), 0);

         //valid cases - namedConstants
         assertEquals(namedconst("one", 1).getValue(), 1);
         assertEquals(namedconst("zero", 0).getValue(), 0);
         assertEquals(namedconst("negative", -1).getValue(), -1);

         //invalid cases - should throw runTimeExceptions
        checkinvalidValue(add(con(1), con(2)));
        checkinvalidValue(sub(con(3), con(2)));
        checkinvalidValue(mult(con(3), con(2)));
        checkinvalidValue(div(con(3), con(2)));
        checkinvalidValue(log(con(1)));
        checkinvalidValue(neg(con(2)));
        checkinvalidValue(exp(con(1)));
        checkinvalidValue(var("test"));
    }
}