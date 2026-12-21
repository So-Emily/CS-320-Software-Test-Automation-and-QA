package contact;

public class Contact {

	// Contact Information
	private final String contactID;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	// Contact Constructor
	public Contact(String contactID, String firstName, String lastName, String phone, 
			String address) {
		
		// Validate contact ID
		if (contactID == null || contactID.length() > 10) {
			throw new IllegalArgumentException(
					"Contact ID cannot be null or exceed 10 characters!");
		}
		
		this.contactID = contactID;
		
		// Set remaining contact info using validation setters
		setFirstName(firstName);
		setLastName(lastName);
		setPhone(phone);
		setAddress(address);
	}
	
	// Getter Methods
	public String getContactID() {
		return contactID;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public String getAddress() {
		return address;
	}
	
	// Setter Methods
	
	// Update first name
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException(
					"First name cannot be null or exceed 10 characters!");
		}
		
		this.firstName = firstName;
	}
	
	// Update last name
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException(
					"Last name cannot be null or exceed 10 characters!");
		}
		
		this.lastName = lastName;
	}
	
	// Update phone number
	public void setPhone(String phone) {
		if (phone == null || !phone.matches("[0-9]{10}")) {
			throw new IllegalArgumentException(
					"Phone number must contain exactly 10 digits!");
		}
		
		this.phone = phone;
	}
	
	// Update address
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Address cannot be null or exceed 30 characters!");
		}
		
		this.address = address;
	}
}