/**
 * Defines objects of type Customer,
 * and returns it in comma separated form
 * with getFileData. Is dependent on the Person
 * Class for both of its methods.
 */
public class Customer extends Person{
	public String customerId;
	public String accountNumber;
	
	/**Constructs an object of type Customer, basing itself off of Person
	 * but adding customerId and accountNumber.
	 * @param firstName The first name of the customer.
	 * @param lastName The last name of the customer.
	 * @param address The address of the customer.
	 * @param phoneNumber The phone number of the customer.
	 * @param email The email of the customer.
	 * @param customerId The ID associated with the customer.
	 * @param accountNumber The account number associated with the customer's job listing.
	 */
	public Customer(String firstName, String lastName, String address, String phoneNumber, String email, String customerId, String accountNumber) {
		super(firstName, lastName, address, phoneNumber, email);
		this.customerId = customerId;
		this.accountNumber = accountNumber;
	}
	
	/**
	 * Returns Customer object as a comma separated String.
	 */
	public String getFileData() {
		String fullString = "";
		Person person = new Person(firstName, lastName, address, phoneNumber, email);
		fullString = customerId + "," + person.getFileData();
		return fullString;
	}
}
