package util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtilTest {

    @Test
    void testToTitleCaseNormalStrings() {
        assertEquals("Yi Wang", Util.toTitleCase("yi wang"));
        assertEquals("Strawberry Cheesecake And Lemons", Util.toTitleCase("StRaWbErRy cheesecake AND LEMONS"));
        assertEquals("Programming", Util.toTitleCase("pROGRAMMING"));
    }

    @Test
    void testToTitleCaseEdgeCases() {
        assertNull(Util.toTitleCase(null));
        assertEquals("", Util.toTitleCase(""));
        assertEquals("Hello Welcome", Util.toTitleCase("hello  welcome").replace("  ", " "));
    }
}