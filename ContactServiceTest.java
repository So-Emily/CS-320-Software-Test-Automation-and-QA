// Contact Service Test
package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    // Test Helper

    // Create a service containing a valid contact
    private ContactService createTestService() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
            "C001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        service.addContact(contact);

        return service;
    }

    // Add Contact Tests

    // Test adding a contact
    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact(
            "C001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        service.addContact(contact);

        assertEquals(contact, service.getContact("C001"));
    }

    // Verify multiple contacts with unique IDs can be added
    @Test
    public void testAddMultipleContacts() {
        ContactService service = new ContactService();

        Contact contact1 = new Contact(
            "C001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        Contact contact2 = new Contact(
            "C002", "Sarah", "Jones",
            "5305555678", "456 Oak Ave"
        );

        service.addContact(contact1);
        service.addContact(contact2);

        assertSame(contact1, service.getContact("C001"));
        assertSame(contact2, service.getContact("C002"));
    }

    // Test rejecting duplicate contact IDs
    @Test
    public void testDuplicateContactID() {
        ContactService service = new ContactService();

        Contact contact1 = new Contact(
            "C001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        Contact contact2 = new Contact(
            "C001", "Sarah", "Jones",
            "5305555678", "456 Oak Ave"
        );

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(contact2));

        // Verify the original contact remains unchanged
        assertSame(contact1, service.getContact("C001"));
        assertEquals("Emily", service.getContact("C001").getFirstName());
        assertEquals("Smith", service.getContact("C001").getLastName());
        assertEquals("5305551234", service.getContact("C001").getPhone());
        assertEquals("123 Main St", service.getContact("C001").getAddress());
    }

    // Verify a null contact cannot be added
    @Test
    public void testNullContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(null);
        });
    }

    // Delete Contact Tests

    // Test deleting a contact
    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();

        Contact contact1 = new Contact(
            "C001", "Emily", "Smith",
            "5305551234", "123 Main St"
        );

        Contact contact2 = new Contact(
            "C002", "Sarah", "Jones",
            "5305555678", "456 Oak Ave"
        );

        service.addContact(contact1);
        service.addContact(contact2);

        service.deleteContact("C001");

        // Verify the deleted contact no longer exists
        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("C001");
        });

        // Verify the other contact remains unchanged
        assertSame(contact2, service.getContact("C002"));
    }

    // Valid Contact Update Tests

    // Test updating contact information

    // Verify a contact's first name can be updated
    @Test
    public void testUpdateFirstName() {
        ContactService service = createTestService();

        service.updateFirstName("C001", "Sarah");

        Contact contact = service.getContact("C001");

        assertEquals("Sarah", contact.getFirstName());

        // Verify the remaining contact information is unchanged
        assertEquals("C001", contact.getContactID());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Verify a contact's last name can be updated
    @Test
    public void testUpdateLastName() {
        ContactService service = createTestService();

        service.updateLastName("C001", "Johnson");

        Contact contact = service.getContact("C001");

        assertEquals("Johnson", contact.getLastName());

        // Verify the remaining contact information is unchanged
        assertEquals("C001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Verify a contact's phone number can be updated
    @Test
    public void testUpdatePhone() {
        ContactService service = createTestService();

        service.updatePhone("C001", "5305555678");

        Contact contact = service.getContact("C001");

        assertEquals("5305555678", contact.getPhone());

        // Verify the remaining contact information is unchanged
        assertEquals("C001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Verify a contact's address can be updated
    @Test
    public void testUpdateAddress() {
        ContactService service = createTestService();

        service.updateAddress("C001", "456 Oak Ave");

        Contact contact = service.getContact("C001");

        assertEquals("456 Oak Ave", contact.getAddress());

        // Verify the remaining contact information is unchanged
        assertEquals("C001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
    }

    // Invalid Contact ID Tests

    // Test operations with nonexistent contact IDs
    @Test
    public void testInvalidContactID() {
        ContactService service = createTestService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("C999");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("C999");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("C999", "Sarah");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("C999", "Johnson");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhone("C999", "5305555678");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress("C999", "456 Oak Ave");
        });

        // Verify the existing contact remains unchanged
        Contact contact = service.getContact("C001");

        assertEquals("C001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Invalid Contact Update Tests

    // Verify rejected service updates preserve contact information
    @Test
    public void testInvalidUpdates() {
        ContactService service = createTestService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("C001", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("C001", "Richardsons");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhone("C001", "530555ABCD");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress(
                "C001", "123456 North Willow Creek Drive");
        });

        // Verify the original contact information remains unchanged
        Contact contact = service.getContact("C001");

        assertEquals("C001", contact.getContactID());
        assertEquals("Emily", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5305551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }
}