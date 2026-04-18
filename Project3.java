/*
 * Author:		Mark Cullinane
 * Title:		Work Order Generator
 * 
 * Given a file holding employee information (employee_data.csv) and two files holding job information of 
 * two separate tiers (tier1_ticket_data.csv and tier2_data.csv), sorts the employees and gives them jobs 
 * based on their employee tier according to the ticket data tier. Employees with a tier of 1 will be 
 * assigned to tier 1 jobs only, and employees with a tier of 2 will be assigned to tier 2 jobs only. 
 * The employees are cycled through such that an employee can have multiple jobs, but each job will 
 * only have exactly 1 employee assigned to it. The program will inform the user of its progress throughout
 * its runtime, and will record its progress through a logger file that will be created near the beginning
 * of the runtime (logger.csv). Upon  assigning the employees to their job listings, the program will create 
 * and fill a new file with the work orders (workorder_data.csv). The program also sends messages in the 
 * console to inform the user of its current progress.
 * */

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Runs methods from all of the classes in order to
 * assign employees to jobs of their appropriate tiers,
 * fill workorder_data.csv with those assignments, and
 * fill logger.csv with a log of what occurs as the program
 * runs. Also sends real time messages in the console 
 * to inform the user of its current progress.
 */
public class Project3 {
	
	/**
	 * Assign employees jobs according to their tiers. Employees with a tier of 1 are assigned jobs of tier 1,
	 * and employees with a tier of 2 are assigned jobs of tier 2. The employees are cycled through such that
	 * an employee can have multiple jobs, but each job will only have exactly 1 employee assigned to it.
	 */
	public static void createWorkOrders() {
		//Sift through tier 2 first and assign tier2 employees to tier 2 tickets.
		int currentNum = 0;
		while(tier2TicketFile.size() > 0) {
			int employeeSize = employeeList.size();
			if(currentNum == employeeSize) {
				currentNum = 0;
			}
			if(employeeList.get(currentNum) instanceof Tier2Employee) {
				//Format the date to be used.
				SimpleDateFormat logDateFormat = new SimpleDateFormat("MM/dd/YYYY HH:mm:ss");
				
				WorkOrder currentWorkOrder = new WorkOrder(employeeList.get(currentNum), tier2TicketFile.remove(), logDateFormat.format(new Date()));
				workOrderList.add(currentWorkOrder);
				currentNum++;
			}
			else {
				currentNum++;
			}
			
		}
		
		currentNum = 0;
		while(tier1TicketFile.size() > 0) {
			int employeeSize = employeeList.size();
			if(currentNum == employeeSize) {
				currentNum = 0;
				
			}
			if(!(employeeList.get(currentNum) instanceof Tier2Employee)) {
				
				//Format the date to be used.
				SimpleDateFormat logDateFormat = new SimpleDateFormat("MM/dd/YYYY HH:mm:ss");
				
				WorkOrder currentWorkOrder = new WorkOrder(employeeList.get(currentNum), tier1TicketFile.remove(), logDateFormat.format(new Date()));
				workOrderList.add(currentWorkOrder);
				currentNum++;
			}
			else {
				currentNum++;
			}
			
		}
	}
	
	
	
	//Initialize the arrayList that will hold employees.
	public static ArrayList<Employee> employeeList = new ArrayList<Employee>();
			
	//Initialize the queues that will hold the individual ticket information from both ticket files, respectively.
	public static Queue<Ticket> tier1TicketFile = new LinkedList<Ticket>();
	public static Queue<Ticket> tier2TicketFile = new LinkedList<Ticket>();
			
	//Initialize the arrayList that will hold each individual completed work order.
	public static ArrayList<WorkOrder> workOrderList = new ArrayList<WorkOrder>();
			
	public static void main(String [] args) {	
		
		//Initialize the names of the files.
		String employeeFileName = "employee_data.csv";
		String tier1TicketFileName = "tier1_ticket_data.csv";
		String tier2TicketFileName = "tier2_ticket_data.csv";
		String workOrderFileName = "workorder_data.csv";
		
		
		
		//Notify the user that the program has started with the name of the program
		System.out.println("Project 3 Work Order Generator");
		System.out.println();
		
		//Notify the user that the program is now loading employee data.
		System.out.println("Loading Employee Data");
		
		//Read the employee data from a file and sort each employee into either Tier2Employee or Employee objects.
		FileHandler.readEmployeeData(employeeFileName);
		
		//Notify the user that the program is now loading ticket data.
		System.out.println("Loading Ticket Data");
		
		//Read the ticket data from both files and put them in their respective ticket queues.
		tier1TicketFile = FileHandler.readTicketData(tier1TicketFileName);
		tier2TicketFile = FileHandler.readTicketData(tier2TicketFileName);
		
		//Notify the user that the program is now creating work orders.
		System.out.println("Creating Work Orders");
		
		//Construct the work orders from the collected data.
		createWorkOrders();
		
		//Notify the user that the program is now writing the work order data to "workorder_data.csv".
		System.out.println("Writing Work Order Data to File");
		
		//Write the work order data to "workorder_data.csv"
		FileHandler.writeData(workOrderFileName);
		
		//Notify the user that the program is now exiting, and update the logger.
		System.out.println("Work Orders Created. Program Exiting");
		FileHandler.logger("Work Order File Created. Program Exiting");
	}

}
