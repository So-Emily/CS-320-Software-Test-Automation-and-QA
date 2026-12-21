// Contact Test
package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class ContactTest {

    // Time to add some Test Helpers because this turned into a lot of contact tests!

    // Creating a valid contact for testing update operations
    private Contact createTestContact() {
        return new Contact(
            "CON001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );
    }

    // Verify the original contact information remains unchanged
    private void assertContactUnchanged(Contact contact) {
        assertEquals("CON001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Valid Contact Tests

    // Verify a valid contact is created with the correct information
    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "CON001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        assertEquals("CON001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Boundary Tests

    // Verify a contact ID of exactly 10 characters is accepted
    @Test
    public void testMaxLengthContactID() {
        String maxID = "CON0000001";

        Contact contact = new Contact(
            maxID, "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        assertEquals(maxID, contact.getContactID());
    }

    // Verify a first name of exactly 10 characters is accepted
    @Test
    public void testMaxLengthFirstName() {
        String maxFirstName = "Alexandria";

        Contact contact = new Contact(
            "CON001", maxFirstName, "Smith",
            "5305551234", "123 Main St"
        );

        assertEquals(maxFirstName, contact.getFirstName());
    }

    // Verify a last name of exactly 10 characters is accepted
    @Test
    public void testMaxLengthLastName() {
        String maxLastName = "Richardson";

        Contact contact = new Contact(
            "CON001", "Emily", maxLastName,
            "5305551234", "123 Main St"
        );

        assertEquals(maxLastName, contact.getLastName());
    }

    // Verify an address of exactly 30 characters is accepted
    @Test
    public void testMaxLengthAddress() {
        String maxAddress = "12345 North Willow Creek Drive";

        Contact contact = new Contact(
            "CON001", "Emily", "Smith",
            "5305551234", maxAddress
        );

        assertEquals(maxAddress, contact.getAddress());
    }

    // Invalid Contact ID Tests

    // Verify a null contact ID is rejected
    @Test
    public void testNullContactID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Emily", "Smith",
                        "5305551234", "123 Main St");
        });
    }

    // Verify a contact ID exceeding 10 characters is rejected
    @Test
    public void testOverlengthContactID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON00000001", "Emily", "Smith",
                        "5305551234", "123 Main St");
        });
    }

    // Invalid First Name Tests

    // Verify a null first name is rejected
    @Test
    public void testNullFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", null, "Smith",
                        "5305551234", "123 Main St");
        });
    }

    // Verify a first name exceeding 10 characters is rejected
    @Test
    public void testOverlengthFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Alexandriaa", "Smith",
                        "5305551234", "123 Main St");
        });
    }

    // Invalid Last Name Tests

    // Verify a null last name is rejected
    @Test
    public void testNullLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", null,
                        "5305551234", "123 Main St");
        });
    }

    // Verify a last name exceeding 10 characters is rejected
    @Test
    public void testOverlengthLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", "Richardsons",
                        "5305551234", "123 Main St");
        });
    }

    // Invalid Phone Number Tests

    // Verify a null phone number is rejected
    @Test
    public void testNullPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", "Smith",
                        null, "123 Main St");
        });
    }

    // Verify a phone number containing only 9 digits is rejected
    @Test
    public void testShortPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", "Smith",
                        "530555123", "123 Main St");
        });
    }

    // Verify a phone number exceeding 10 digits is rejected
    @Test
    public void testOverlengthPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", "Smith",
                        "53055512345", "123 Main St");
        });
    }

    // Verify a phone number containing letters is rejected
    @Test
    public void testNonNumericPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", "Smith",
                        "530555ABCD", "123 Main St");
        });
    }

    // Invalid Address Tests

    // Verify a null address is rejected
    @Test
    public void testNullAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", "Smith",
                        "5305551234", null);
        });
    }

    // Verify an address exceeding 30 characters is rejected
    @Test
    public void testOverlengthAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("CON001", "Emily", "Smith",
                        "5305551234", "123456 North Willow Creek Drive");
        });
    }

    // Valid Contact Update Tests

    // Verify a contact's first name can be updated
    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact(
            "CON001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        contact.setFirstName("Sarah");

        assertEquals("Sarah", contact.getFirstName());

        // Verify the remaining contact information is unchanged
        assertEquals("CON001", contact.getContactID());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Verify a contact's last name can be updated
    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact(
            "CON001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        contact.setLastName("Johnson");

        assertEquals("Johnson", contact.getLastName());

        // Verify the remaining contact information is unchanged
        assertEquals("CON001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Verify a contact's phone number can be updated
    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact(
            "CON001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        contact.setPhone("5305555678");

        assertEquals("5305555678", contact.getPhone());

        // Verify the remaining contact information is unchanged
        assertEquals("CON001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Verify a contact's address can be updated
    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact(
            "CON001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        contact.setAddress("456 Oak Ave");

        assertEquals("456 Oak Ave", contact.getAddress());

        // Verify the remaining contact information is unchanged
        assertEquals("CON001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
    }

    // Invalid Contact Update Tests

    // Verify a null first name update is rejected
    @Test
    public void testUpdateNullFirstName() {
        Contact contact = createTestContact();

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });

        // Verify the original contact information remains unchanged
        assertContactUnchanged(contact);
    }

    // Verify an overlength last name update is rejected
    @Test
    public void testUpdateOverlengthLastName() {
        Contact contact = createTestContact();

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("Richardsons");
        });

        // Verify the original contact information remains unchanged
        assertContactUnchanged(contact);
    }

    // Verify a phone number containing only 9 digits is rejected
    @Test
    public void testUpdateShortPhone() {
        Contact contact = createTestContact();

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("530555123");
        });

        // Verify the original contact information remains unchanged
        assertContactUnchanged(contact);
    }

    // Verify a phone number containing letters is rejected
    @Test
    public void testUpdateNonNumericPhone() {
        Contact contact = createTestContact();

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("530555ABCD");
        });

        // Verify the original contact information remains unchanged
        assertContactUnchanged(contact);
    }

    // Verify an overlength address update is rejected
    @Test
    public void testUpdateOverlengthAddress() {
        Contact contact = createTestContact();

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("123456 North Willow Creek Drive");
        });

        // Verify the original contact information remains unchanged
        assertContactUnchanged(contact);
    }

    // Contact ID Immutability Test

    // Verify the contact ID is private, final, and has no public setter
    @Test
    public void testContactIDImmutable() throws NoSuchFieldException {
        Field idField = Contact.class.getDeclaredField("contactID");

        assertTrue(Modifier.isPrivate(idField.getModifiers()));
        assertTrue(Modifier.isFinal(idField.getModifiers()));

        assertThrows(NoSuchMethodException.class, () -> {
            Contact.class.getMethod("setContactID", String.class);
        });
    }
}