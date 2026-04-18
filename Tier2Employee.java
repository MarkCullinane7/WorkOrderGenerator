/**
 * Defines objects of type Tier2Employee,
 * and returns it in comma separated form
 * with getFileData. Is dependent on the Employee
 * Class for both of its methods.
 */
public class Tier2Employee extends Employee {
	public String certification;
	
	/**
	 * Constructs an object of type Tier2Employee, basing itself off of Employee,
	 * but adding certification.
	 * @param firstName The first name of the employee.
	 * @param lastName The last name of the employee.
	 * @param address The address of the employee.
	 * @param phoneNumber The phone number of the employee.
	 * @param email The email of the employee.
	 * @param employeeId The ID of the employee.
	 * @param clockedIn The time the employee clocks in to work.
	 * @param hiredDate The date that the employee is hired.
	 * @param certification The additional certification that the employee has.
	 */
	Tier2Employee(String firstName, String lastName, String address, String phoneNumber,
			String email, String employeeId, String clockedIn, String hiredDate, String certification){
		
		super(firstName, lastName, address, phoneNumber,
			 email, employeeId, clockedIn, hiredDate);

		this.certification = certification;
		
	}
	
	/**
	 * Return Tier2Employee object as a comma separated String.
	 */
	public String getFileData() {
		String fullString = "";
		Employee employee = new Employee(firstName, lastName, address, phoneNumber, email, employeeId, clockedIn, hiredDate);
		fullString = employee.getFileData() + "," + certification;
		return fullString;
	}
}
