import org.example.Address;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void testIsPostalCodeValid() {
        assertTrue(Address.isPostalCodeValid("H3Z2Y7"));
        assertTrue(Address.isPostalCodeValid("a1b2c3"));
        assertFalse(Address.isPostalCodeValid("A1B 2C3"));
        assertFalse(Address.isPostalCodeValid("1A2B3C"));
        assertFalse(Address.isPostalCodeValid("A1B2C"));
        assertFalse(Address.isPostalCodeValid(""));
        assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    void testConstructorValid() {
        Address addr = new Address(727, "Du-Croix Av", "Montreal", Address.Province.QC, "x3z2y7");
        assertEquals(727, addr.getStreetNo());
        assertEquals("Du-Croix Av", addr.getStreet());
        assertEquals("Montreal", addr.getCity());
        assertEquals(Address.Province.QC, addr.getProvince());
        assertEquals("X3Z2Y7", addr.getPostalCode());
    }

    @Test
    void testConstructorInvalidSetsNulls() {
        Address addr = new Address(727, "Du-Croix Av", "Montreal", Address.Province.QC, "INVALID");
        assertEquals(0, addr.getStreetNo());
        assertNull(addr.getStreet());
        assertNull(addr.getCity());
        assertNull(addr.getProvince());
        assertNull(addr.getPostalCode());
    }

    @Test
    void testSetPostalCode() {
        Address addr = new Address(123, "Main St", "Montreal", Address.Province.QC, "H3Z2Y7");

        addr.setPostalCode("m5v3l9");
        assertEquals("M5V3L9", addr.getPostalCode());

        addr.setPostalCode("123456");
        assertEquals("M5V3L9", addr.getPostalCode());

        addr.setPostalCode(null);
        assertEquals("M5V3L9", addr.getPostalCode());
    }

    @Test
    void testEqualsAndToString() {
        Address addr1 = new Address(727, "Decarie Blvd", "Montreal", Address.Province.QC, "X3z2y7");
        Address addr2 = new Address(727, "Decarie Blvd", "Montreal", Address.Province.QC, "X3Z2Y7");
        Address addr3 = new Address(456, "Saint-Denis Blvd", "Toronto", Address.Province.ON, "A5V3L9");

        assertEquals(addr1, addr2);
        assertNotEquals(addr1, addr3);
        assertTrue(addr1.toString().contains("X3Z2Y7"));
    }
}