/**
 * Defines objects of type Person,
 * and returns it in comma separated form
 * with getFileData.
 */
public class Person {
	public String firstName;
	public String lastName;
	public String address;
	public String phoneNumber;
	public String email;
	
	/**Constructs an object of type Person.
	 * @param firstName The first name of the person.
	 * @param lastName The last name of the person.
	 * @param address The address of the person.
	 * @param phoneNumber The phone number of the person.
	 * @param email The email of the person.
	 */
	Person(String firstName, String lastName, String address, String phoneNumber, String email) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}
	
	/**
	 * Returns Person object as a comma separated String.
	 */
	public String getFileData() {
		String fullString = "";
		fullString = firstName + "," + lastName;
		return fullString;
	}
	
	
}
