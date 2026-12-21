// Contact Service
package contact;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    // Store contacts using their unique IDs
    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a new contact
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException(
                "Contact cannot be null!");
        }

        if (contacts.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException(
                "Contact ID already exists!");
        }

        contacts.put(contact.getContactID(), contact);
    }

    // Delete a contact by ID
    public void deleteContact(String contactID) {
        if (contacts.remove(contactID) == null) {
            throw new IllegalArgumentException(
                "Contact ID not found!");
        }
    }

    // Update a contact's first name
    public void updateFirstName(String contactID, String firstName) {
        getContact(contactID).setFirstName(firstName);
    }

    // Update a contact's last name
    public void updateLastName(String contactID, String lastName) {
        getContact(contactID).setLastName(lastName);
    }

    // Update a contact's phone number
    public void updatePhone(String contactID, String phone) {
        getContact(contactID).setPhone(phone);
    }

    // Update a contact's address
    public void updateAddress(String contactID, String address) {
        getContact(contactID).setAddress(address);
    }

    // Find a contact by ID
    public Contact getContact(String contactID) {
        Contact contact = contacts.get(contactID);

        if (contact == null) {
            throw new IllegalArgumentException(
                "Contact ID not found!");
        }

        return contact;
    }
}