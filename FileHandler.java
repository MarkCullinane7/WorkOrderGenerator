import java.util.LinkedList;
import java.util.Scanner;
import java.util.Date;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;

/**
 * Handles the sorting, creation, and organization of the files,
 * as well as the output to logger.csv and workorder_data.csv.
 */
public class FileHandler {
	
	/**
	 * Writes out the data for each WorkOrder object in the workOrderList to the file.
	 * @param workOrderFileName The name of the file that is to contain work order data.
	 */
	public static void writeData(String workOrderFileName) {
		
		//Write to logger that work order data is being written to file.
		logger("Writing Work Order Data to File");
		
		//Create file to store work order data.
		File workFile = new File(workOrderFileName);
		try {
			workFile.createNewFile();
			
			//Create the writer that will write a line to the work file.
			PrintWriter workWriter = new PrintWriter(new FileWriter(workFile, true));
			
			workWriter.println("customer_id,customer_first_name,customer_last_name,ticket_id,ticket_createdAt,workorder_createdAt,employee_id,employee_first_name,employee_last_name,clocked_in,certification");
			
			for(int i = 0; i < Project3.workOrderList.size(); i++) {
				
				WorkOrder currentWorkItem = Project3.workOrderList.get(i);
				
				workWriter.println(currentWorkItem.getFileData().trim());
				logger((currentWorkItem.getFileData()).trim());
			}
			
			workWriter.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * Loads the data from the employee file and sorts them into either tier 1 or tier 2.
	 * @param employeeFileName The name of the file that is to contain employee data.
	 */
	public static void readEmployeeData(String employeeFileName) {
		logger("Loading Employee Data");
		int currentCount = 0;
		String firstName = "";
		String lastName = "";
		String address = "";
		String phoneNumber = "";
		String email = "";
		String employeeId = "";
		String clockedIn = "";
		String hiredDate = "";
		String tier = "";
		String certification = "";
		try {
			File employFile = new File(employeeFileName);
			Scanner fileScnr = new Scanner(employFile);
			fileScnr.useDelimiter(",|\\n");
			
			
			
			while(fileScnr.hasNext()) {
				String currentItem = fileScnr.next();
				if(currentCount == 0) {
					employeeId = currentItem;
				
					currentCount++;
				}
				else if(currentCount == 1) {
					firstName = currentItem;
					
					currentCount++;
				}
				else if(currentCount == 2) {
					lastName = currentItem;
					currentCount++;
				}
				else if(currentCount == 3) {
					email = currentItem;
					currentCount++;
				}
				else if(currentCount == 4) {
					address = currentItem;
					currentCount++;
				}
				else if(currentCount == 5) {
					phoneNumber = currentItem;
					currentCount++;
				}
				else if(currentCount == 6) {
					clockedIn = currentItem;
					currentCount++;
				}
				else if(currentCount == 7) {
					hiredDate = currentItem;
					currentCount++;
				}
				else if(currentCount == 8) {
					tier = currentItem;
					currentCount++;
				}
				else if(currentCount == 9) {
					
					certification = currentItem;
					
					if(tier.equals("tier1")) {
						
						Employee normalEmployee = new Employee(firstName, lastName, address, phoneNumber,
								email, employeeId, clockedIn, hiredDate);
						Project3.employeeList.add(normalEmployee);
						currentCount = 0;
						firstName = "";
						lastName = "";
						address = "";
						phoneNumber = "";
						email = "";
						employeeId = "";
						clockedIn = "";
						hiredDate = "";
						tier = "";
						certification = "";
						
					}
					
					//If the end of the line is reached and the tier is tier2, add Tier2Employee object to employeeList.
					else if(tier.equals("tier2")) {
						Tier2Employee tier2Employee = new Tier2Employee(firstName, lastName, address, phoneNumber,
								 email, employeeId, clockedIn, hiredDate, certification);
						Project3.employeeList.add(tier2Employee);
						currentCount = 0;
						firstName = "";
						lastName = "";
						address = "";
						phoneNumber = "";
						email = "";
						employeeId = "";
						clockedIn = "";
						hiredDate = "";
						tier = "";
						certification = "";
					}
					
					//If what has been read is the header, then ignore and move to next line.
					else if(tier.equals("tier")) {
						currentCount = 0;
						firstName = "";
						lastName = "";
						address = "";
						phoneNumber = "";
						email = "";
						employeeId = "";
						clockedIn = "";
						hiredDate = "";
						tier = "";
						certification = "";
					}
					
				}
			}
			
			fileScnr.close();
		}
		
		catch(FileNotFoundException e) {
			System.out.println("File not found");
		}
	}
	
	/**
	 * Loads the data from a ticket file.
	 * @return LinkedList<Ticket> Returns a list filled with ticket objects.
	 */
	public static LinkedList<Ticket> readTicketData(String ticketFileName){
		logger("Loading Ticket Data");
		LinkedList<Ticket> sortedData = new LinkedList<Ticket>();
		int currentCount = 0;
		boolean passedHeader = false;
		String customerId = "";
		String firstName = "";
		String lastName = "";
		String address = "";
		String phoneNumber = "";
		String email = "";
		String ticketId = "";
		String accountNumber = "";
		String createdAt = "";
		
		try {
		File ticketFile = new File(ticketFileName);
		Scanner fileScnr = new Scanner(ticketFile);
		fileScnr.useDelimiter(",|\\n");
		
		while(fileScnr.hasNext()) {
			String currentItem = fileScnr.next();
			if (currentCount == 0) {
				customerId = currentItem;
				currentCount++;
			}
			else if (currentCount == 1) {
				firstName = currentItem;
				currentCount++;
			}
			else if (currentCount == 2) {
				lastName = currentItem;
				currentCount++;
			}
			else if (currentCount == 3) {
				email = currentItem;
				currentCount++;
			}
			else if (currentCount == 4) {
				address = currentItem;
				currentCount++;
			}
			else if (currentCount == 5) {
				phoneNumber = currentItem;
				currentCount++;
			}
			else if (currentCount == 6) {
				accountNumber = currentItem;
				currentCount++;
			}
			else if (currentCount == 7) {
				ticketId = currentItem;
				ticketId = ticketId.trim();
				currentCount++;
			}
			else if (currentCount == 8) {
				createdAt = currentItem;
				currentCount++;
				
				if(passedHeader) {
					//Ticket cannot exist without an instance of Customer.
					Customer currentCustomer = new Customer(firstName, lastName, address, phoneNumber, email, customerId, accountNumber);
					Ticket currentTicket = new Ticket(currentCustomer, createdAt, ticketId);
					sortedData.add(currentTicket);
					customerId = "";
					firstName = "";
					lastName = "";
					address = "";
					phoneNumber = "";
					email = "";
					ticketId = "";
					accountNumber = "";
					createdAt = "";
				}
				passedHeader = true;
				currentCount = 0;
				
			}
			
		}
		
		
		
		fileScnr.close();
		}
		catch(IOException e){
			e.printStackTrace();
		}
		
		return sortedData;
	}
	
	//Writes a string to the log file along with the current date and time.
	public static void logger(String userString) {
		
		try {
			
			//Initialize variable that will hold full string.
			String fullString = "";
			
			//Format the date to be used.
			SimpleDateFormat logDateFormat = new SimpleDateFormat("MM/dd/YYYY HH:mm:ss");
			
			//Establish the full string to be printed.
			fullString = "log: " + logDateFormat.format(new Date()) + " : " + userString;
			
			//Create logger file on first run. On subsequent runs, createNewFile() will be ignored.
			File loggerFile = new File("logger.csv");
			loggerFile.createNewFile();
			
			//Create the writer that will add a line to the logger file.
			PrintWriter logWriter = new PrintWriter(new FileWriter(loggerFile, true));
			
			//Write the completed string to the logger file.
			logWriter.println(fullString);
			
			//Close the file writer.
			logWriter.close();
			
			} catch (IOException e) {
				e.printStackTrace();
			
		}
	}
}
