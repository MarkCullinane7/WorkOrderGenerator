/**
 * Defines objects of type Ticket,
 * and returns it in comma separated form
 * with getFileData. Aggregates a Customer
 * Class for both of its methods.
 */
public class Ticket {
	public Customer customer;
	public String createdAt;
	public String ticketId;
	
	/**
	 * Constructs an object of type Ticket, basing itself off of Customer,
	 * but adding ticketId and createdAt.
	 * @param customer The customer holding the ticket.
	 * @param createdAt The time the ticket is created.
	 * @param ticketId The ID associated with the ticket.
	 */
	public Ticket(Customer customer, String createdAt, String ticketId) {
		this.customer = customer;
		this.createdAt = createdAt;
		this.ticketId = ticketId;
	}
	
	/**
	 * Returns Ticket object as a comma separated String.
	 */
	public String getFileData() {
		String fullString = "";
		fullString = customer.getFileData() + "," + ticketId + "," + createdAt;
		return fullString;
	}
}
