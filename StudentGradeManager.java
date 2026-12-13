import java.util.Scanner;
/**
 * A console-based application to store, view, search, and analyze student grades.
 */
public class StudentGradeManager {
	public static void main(String[] args) {
		// Initialize Scanner to read user input from the console
		Scanner input = new Scanner(System.in);
		// Set maximum capacity and create parallel arrays to store names and grades
		final int max = 50;
		String[] names = new String[max];
		double[] grades = new double[max];
		// Tracks the current number of stored students
		int count = 0;
		
		// Main program loop: keeps displaying the menu until the user chooses to exit
		boolean running = true;
		while(running) {
			System.out.println("Welcome to Student Grade Management System");
			System.out.println("1.Add Student and Grade");
			System.out.println("2.Display All Student and Grades");
			System.out.println("3.Find a Student's Grade");
			System.out.println("4.Calculate the Class Average");
			System.out.println("5.Find the Highest and Lowest Grades");
			System.out.println("6.Exit Program");
			System.out.println("Please enter your choice (1-6): ");
			// Validate that the user entered an integer for the menu choice
			int choice;
			if(input.hasNextInt()) {
				choice = input.nextInt();
				// Consume the leftover newline character
				input.nextLine();}
			else {
				System.out.println("Invalid option, Please enter your choice (1-6): ");
				// Clear the invalid input from the scanner
				input.nextLine();
				// Restart the loop
				continue;
			}
			// Execute actions based on the user's menu selection
			switch(choice) {
			// ADD A NEW STUDENT AND GRADE
			case 1:
				if(count>=max) {
					System.out.println("Error: Max capcity reached");
					break;
				}
				System.out.print("Enter Students Name: ");
				String name = input.nextLine();
				System.out.print("Enter Students Grade: ");
				// Validate that the grade entered is a valid number
				if(input.hasNextDouble()) {
					double grade = input.nextDouble();
					// Consume leftover newline
					input.nextLine();
					// Ensure the grade falls within the valid 0-100 range
					if(grade < 0 || grade > 100) {
						System.out.println("Invalid grade. Please enter value between 0 and 100.");
					}
					// Save data to the arrays and increment the student counter
					else {
						names[count]=name;
						grades[count]=grade;
						count++;
						System.out.println("Student name and grade added successfully.");
					}
				}
				// Clear invalid input
				else {
					System.out.println("Invalid grade. Please enter value between 0 and 100.");
					input.nextLine();
				}
				break;
			// DISPLAY ALL RECORDS
			case 2:
				if(count==0) {
					System.out.println("No student records.");}
				else {
					// Loop through all stored records and print them
					System.out.println("List of Students and Grades:");
					for(int i =0; i <count; i++) {
						System.out.println((i+1)+"Name: "+names[i]+" - "+grades[i]);}
				}
				break;
			// SEARCH FOR A STUDENT
			case 3:
				if(count==0) {
					System.out.println("No student records.");
					break;}
				System.out.print("Enter Students name: ");
				String search = input.nextLine();
				boolean found = false;
				// Perform a case-insensitive linear search through the names array
				for(int i=0; i<count; i++) {
					if(names[i].equalsIgnoreCase(search)) {
						System.out.println(names[i]+"'s Grade: "+grades[i]);
						found = true;
						break;}
				}
				if(!found) {
					System.out.println(search+" Not found in Student list.");}
				break;
			// CALCULATE CLASS AVERAGE
			case 4:
				if(count==0) {
					System.out.println("No student records.");}
				else {
					// Sum all grades currently stored
					double sum = 0;
					for(int i=0; i<count;i++) {
						sum+=grades[i];}
				double ave = sum/count;
				System.out.println("Class Average: "+ave);
				}
				break;
			// FIND HIGHEST AND LOWEST GRADES
			case 5:
				if(count==0) {
					System.out.println("No student records.");}
				// Track the array indices of the highest and lowest grades
				else {
					int high =0;
					int low =0;
					for(int i=0; i<count;i++) {
						if(grades[i]>grades[high]) {
							// Update index if a higher grade is found
							high = i;}
						if(grades[i]<grades[low]) {
							// Update index if a lower grade is found
							low = i;}
					}
					System.out.println("Highest Grade: "+names[high]+" - "+grades[high]);
					System.out.println("Lowest Grade: "+names[low]+" - "+grades[low]);
				}
				break;
			// EXIT PROGRAM
			case 6:
				System.out.println("Exiting the Program");
				running = false;
				break;
			// HANDLE NUMBERS OUTSIDE 1-6
			default:
				System.out.println("Invalid choice. Please selct an option between 1 and 6.");
			}
		}
		// Close the scanner resource to prevent memory leaks
		input.close();}	
}
