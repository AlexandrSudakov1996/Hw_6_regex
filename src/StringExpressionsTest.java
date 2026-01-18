import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringExpressionsTest {

    @Test
    void isNumber() {
        assertTrue(StringExpressions.isNumber("4"));
        assertTrue(StringExpressions.isNumber("1342839795"));
        assertTrue(StringExpressions.isNumber("3.14"));
        assertTrue(StringExpressions.isNumber("43333.333"));
        assertTrue(StringExpressions.isNumber("-43333.333"));
        assertTrue(StringExpressions.isNumber("-4"));
        assertTrue(StringExpressions.isNumber("0"));
        assertTrue(StringExpressions.isNumber("0.2345"));
        assertTrue(StringExpressions.isNumber("-0.2345"));
        assertFalse(StringExpressions.isNumber("4..12"));
        assertFalse(StringExpressions.isNumber("4c12"));
        assertFalse(StringExpressions.isNumber("x12"));
        assertFalse(StringExpressions.isNumber("4 12"));
        assertFalse(StringExpressions.isNumber("4,12"));
        assertFalse(StringExpressions.isNumber("011"));
        assertFalse(StringExpressions.isNumber("-011"));

    }

    @Test
    void isEmailCoIlMailRu() {
        assertTrue(StringExpressions.isEmailCoIlMailRu("t%u@12.co.il"));
        assertTrue(StringExpressions.isEmailCoIlMailRu("t#u@t.mail.ru"));
        assertTrue(StringExpressions.isEmailCoIlMailRu("12_5-6*@y.co.il"));

        assertFalse(StringExpressions.isEmailCoIlMailRu("t,u@12.co.il"));// , - disallowed
        assertFalse(StringExpressions.isEmailCoIlMailRu("t u@12.co.il"));// space disallowed
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@1#2.co.il"));// after @ the symbol # disallowed
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@12.mail1ru"));// neither .co.il nor mail.ru
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@12co.il"));// neither .co.il nor mail.ru		assertFalse(StringExpressions.isEmailCoIlMailRu("ttu12.co.il"));// no @
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@1_2.co.il"));// after @ the symbol _ disallowed

    }

}