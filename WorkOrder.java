/**
 * Defines objects of type WorkOrder,
 * and returns it in comma separated form
 * with getFileData. Aggregates a Ticket and Employee
 * Class for both of its methods.
 */
public class WorkOrder {
	public Employee employee;
	public Ticket ticket;
	public String createdAt;
	
	/**
	 * Constructs an object of type Ticket, basing itself off of Ticket and Employee,
	 * but adding createdAt.
	 * @param employee
	 * @param ticket
	 * @param createdAt
	 */
	public WorkOrder(Employee employee, Ticket ticket, String createdAt) {
		this.employee = employee;
		this.ticket = ticket;
		this.createdAt = createdAt;
	}
	
	/**
	 * Returns WorkOrder object as a comma separated String.
	 */
	public String getFileData() {
		String fullString = "";
		fullString = ticket.getFileData().trim() + "," + createdAt.trim() + "," + employee.getFileData().trim();
		return fullString;
	}
}
