import org.example.Address;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddressTest {

    @Test
    void testIsPostalCodeValid() {
        assertTrue(Address.isPostalCodeValid("H3Z2Y7"));   // uppercase
        assertTrue(Address.isPostalCodeValid("a1b2c3"));   // lowercase
        assertFalse(Address.isPostalCodeValid("A1B 2C3")); // length 7
        assertFalse(Address.isPostalCodeValid("1A2B3C"));  // wrong pattern
        assertFalse(Address.isPostalCodeValid("A1B2C"));   // length 5
        assertFalse(Address.isPostalCodeValid(null));      // null check
    }
}
