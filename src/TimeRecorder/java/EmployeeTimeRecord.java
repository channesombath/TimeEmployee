package TimeRecorder.java;

//This program records employees' working hours for a week (Monday–Friday)
//and computes totals per day and per employee.

import java.util.Scanner;

public class EmployeeTimeRecord {
	/** The standard number of work days in a week. */
	private final int NUM_OF_WORK_DAYS = 5; 
	/** 2D array to store hours where rows are employee and columns array */
	private int[][] hours;
	/** Days off the work week.  */
	private enum WeekDays {Monday, Tuesday, Wendesday, Thursday, Friday};
	/**Array to store the sun of hours for each specific weekday.*/
	private int[] dayHours = new int[WeekDays.values().length];
	/** Array to store the sun of hours for each specific employee.*/
	private int[] weekHours;
	/** Main entry point of the application.
	 *
	 *  @param args command-line arguments (not used)
	 */
	public static void main(String[] args) {

		EmployeeTimeRecord myTimeRecoder = new EmployeeTimeRecord ();

		myTimeRecoder.getData();

		myTimeRecoder.computeTotalPerWeekDay();
		myTimeRecoder.computeTotalPerEmployee();

		myTimeRecoder.printResults();

	}

	public void getData() {

		Scanner myScanner = new Scanner(System.in);

		System.out.print("How many employees do you want" +
				"to process for their work time? ");

		int numOfEmployees = myScanner.nextInt();

		hours = new int[numOfEmployees][NUM_OF_WORK_DAYS];

		for(int employeeCount=0; employeeCount < hours.length; employeeCount++) {

			System.out.println("Input work time for Employee " + (employeeCount+1) + ": ");

			for(WeekDays currentDay:WeekDays.values()) {

				System.out.print("  Input work time for Employee " + (employeeCount+1) 
						+ " on " + currentDay + ": ");
				hours[employeeCount][currentDay.ordinal()] = myScanner.nextInt();
			}
		}

		myScanner.close();	
	}
	 /**
     * Computes total hours worked across all employees for each weekday.
     */
	public void computeTotalPerWeekDay() {

		for(WeekDays currentDay:WeekDays.values()) {

			dayHours[currentDay.ordinal()] = 0;

			for(int employeeCount=0; employeeCount < hours.length; employeeCount++) {	
				dayHours[currentDay.ordinal()] = dayHours[currentDay.ordinal()] 
						+ hours[employeeCount][currentDay.ordinal()];
			}
		}
	}
	 /**
     * Computes total hours worked per employee across the week.
     */
	public void computeTotalPerEmployee() {

		weekHours = new int[hours.length];

		for(int employeeCount=0; employeeCount < hours.length; employeeCount++) {

			weekHours[employeeCount] = 0;

			for(WeekDays currentDay:WeekDays.values()) {
				weekHours[employeeCount] = weekHours[employeeCount] 
						+ hours[employeeCount][currentDay.ordinal()];
			}
		}

	}
    /**
     * Prints results in tabular format:
     * <ul>
     *   <li>Employee numbers and totals</li>
     *   <li>Daily hours per employee and per weekday</li>
     *   <li>Total hours per employee</li>
     * </ul>
     */
	public void printResults() {

		System.out.println();

		// print the first line: Employee   1   2   3   Totals
		System.out.print("Employee" + addSpace("Employee".length()));

		for(int employeeCount = 0; employeeCount < hours.length; employeeCount++) {
			System.out.print(employeeCount+1 + "\t");
		}

		System.out.print("Totals");
		System.out.println();

		// print work time per each weekday
		for(WeekDays currentDay:WeekDays.values()) {

			System.out.print(currentDay + addSpace(currentDay.name().length()));
			for(int employCount = 0; employCount < hours.length ;employCount++) {
				System.out.print(hours[employCount][currentDay.ordinal()] + "\t");
			}
			System.out.print(dayHours[currentDay.ordinal()]);
			System.out.println();
		}

		// print total per employee
		System.out.print("Total = " + addSpace("Total = ".length()));
		for(int employeeCount = 0; employeeCount < hours.length; employeeCount++) {
			System.out.print(weekHours[employeeCount] +"\t");
		}
	}
	   /**
     * Adds spaces for alignment in output formatting.
     *
     * @param length the length of the current string
     * @return a string of spaces to pad output
     */
	private String addSpace(int length) {

		final int maxWeekDayLength = 9;
		String spaces = " ";

		for(int spaceCount=0; spaceCount < maxWeekDayLength-length; spaceCount++) {
			spaces = spaces + " ";
		}

		return spaces;

	}
}
