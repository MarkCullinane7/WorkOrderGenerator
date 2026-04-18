/**
 * Defines objects of type Employee,
 * and returns it in comma separated form
 * with getFileData. Is dependent on the Person
 * Class for both of its methods.
 */
public class Employee extends Person{
	public String employeeId;
	public String clockedIn;
	public String hiredDate;
	
	/**
	 * Constructs an object of type Employee, basing itself off of Person,
	 * but adding employeeId, clockedIn (clock in time), and hiredDate.
	 * @param firstName The first name of the employee.
	 * @param lastName The last name of the employee.
	 * @param address The address of the employee.
	 * @param phoneNumber The phone number of the employee.
	 * @param email The email of the employee.
	 * @param employeeId The ID of the employee.
	 * @param clockedIn The time the employee clocks in to work.
	 * @param hiredDate The date that the employee is hired.
	 */
	public Employee(String firstName, String lastName, String address, String phoneNumber,
			String email, String employeeId, String clockedIn, String hiredDate) {
		
		super(firstName, lastName, address, phoneNumber, email);
		this.employeeId = employeeId;
		this.clockedIn = clockedIn;
		this.hiredDate = hiredDate;
		
	}
	
	/**
	 * Returns Employee object as a comma separated String.
	 */
	public String getFileData() {
		String fullString = "";
		Person person = new Person(firstName, lastName, address, phoneNumber, email);
		fullString = employeeId + "," + person.getFileData() + "," + clockedIn;
		return fullString;
	}
}
