package hios;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.ArrayList;
import java.util.Iterator;

public class Main{
	private static Scanner sc = new Scanner(System.in);
	private static ArrayList<Patient> patients = new ArrayList<>();
	
	public static void main(String[] args) {
		int choice;
		do {
			System.out.println();
			System.out.println("=== Smart Hospital Billing ===");
			displayMenu();
			System.out.println("Enter choice: ");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1: addInPatient();
					break;
			case 2: addOutPatient();
					break;
			case 3: addEmerPatient();
			        break;
			case 4: displayBills();
					break;
			case 5: searchPatient();
					break;
			case 6: removePatient();
					break;
			case 7: System.out.println("Exiting Program");
					break;
			default:System.out.println("Invalid Input! Input 1 - 5 Only!");
					break;
			}
			
		}while(choice != 7);
		
	}
	
	public static void displayMenu() {
		System.out.println("1: Add In Patient");
		System.out.println("2: Add Out Patient");
		System.out.println("3: Add Emergency Patient");
		System.out.println("4: Display all Bills");
		System.out.println("5: Search Patient ID");
		System.out.println("6: Remove Patient");
		System.out.println("7: Exit program");

	}
	
	public static int readInt(String prompt) {
		while(true) {
			try {
				System.out.println(prompt);
				int value = sc.nextInt();
				sc.nextLine();
				return value;
			}
			catch(InputMismatchException e) {
				System.err.println("Invalid Input! Input Integer Only!");
				sc.nextLine();
			}
		}
	}
	
	public static double readDouble(String prompt) {
		while(true) {
			try {
				System.out.println(prompt);
				double value = sc.nextDouble();
				sc.nextLine();
				return value;
			}
			catch(InputMismatchException e) {
				System.err.println("Invalid Input!");
				sc.nextLine();

			}
		}
	}
	
	public static int readPositiveInteger(String prompt) throws IllegalArgumentException {
		int value = readInt(prompt);
		if(value <= 0) {
			throw new IllegalArgumentException("Input must be positive!s");
		}
		return value;
	}
	
	public static double readPositiveDouble(String prompt) throws InvalidChargeException {
		double value = readDouble(prompt);
		if(value <= 0) {
			throw new InvalidChargeException("Invalid Charge! Input positive charge!");
		}
		return value;
	}
	
	
	public static void addInPatient() {
		try{
			System.out.println();
			System.out.println("----- Add In Patient -----");
			int id = readPositiveInteger("Enter your ID");
			avoidDupli(id);
			System.out.println("Enter your name: ");
			String name = sc.nextLine();
			double consF = readPositiveDouble("Enter Consulation Fee: ");
			int days = readPositiveInteger("For how many days? ");
			double rate = readPositiveDouble("Enter rate: ");
			double medicine = readPositiveDouble("Enter medicine fee: ");
			
			InPatient ip = new InPatient(id, name, consF, days, rate, medicine);
			patients.add(ip);
			System.out.println("In Patient Added Successfully!");
			System.out.println();
		} catch(IllegalArgumentException e ) {
			System.err.println("Error: " + e.getMessage());
		}catch(InvalidChargeException e) {
			System.err.println("Error: " + e.getMessage());
		}
	}
	
	public static void addOutPatient() {
		try {
			System.out.println();
			System.out.println("---- Add Out Patient ----");
			int id = readPositiveInteger("Enter Patient ID: ");
			avoidDupli(id);
			System.out.println("Enter name: ");
			String name = sc.nextLine();
			double consF = readPositiveDouble("Enter Consulation Fee: ");
			double labF = readPositiveDouble("Enter Laboratory Fee: ");
			double medicine = readPositiveDouble("Enter medicine fee: ");
			
			OutPatient op = new OutPatient(id, name, consF, labF, medicine);
			patients.add(op);
			System.out.println("Out Patient Added Successfully!");
			System.out.println();
		}catch(IllegalArgumentException e) {
			System.err.println("Error: " + e.getMessage());
		} catch(InvalidChargeException e) {
			System.err.println("Error: " + e.getMessage());
		}
	}
	
	public static void addEmerPatient() {
		try{
			System.out.println();
			System.out.println("---- Add Emergency Patient ----");
			int id = readPositiveInteger("Enter Patient ID: ");
			avoidDupli(id);
			System.out.println("Enter name: ");
			String name = sc.nextLine();
			double consF = readPositiveDouble("Enter Consulation Fee: ");
			double emerF = readPositiveDouble("Enter Emergency Fee: ");
			double medicine = readPositiveDouble("Enter medicine fee: ");

			EmergencyPatient ep = new EmergencyPatient(id, name, consF, emerF, medicine);
			patients.add(ep);
			System.out.println("Emergency Patient Added");
			System.out.println();
		}catch(IllegalArgumentException e) {
			System.err.println("Error: " + e.getMessage());
		}catch(InvalidChargeException e) {
			System.err.println("Error: " + e.getMessage());
		}
	}
	
	public static void searchPatient() {
		
		if(patients.isEmpty()) {
			System.out.println("No Patient has been added yet");
			return;
		}	
		
		System.out.println();
		System.out.println("---- ID SEARCH ----");
		try {
		int id = readPositiveInteger("Enter ID to search: ");
		boolean found = false;
		for(Patient p : patients) {
			if(p.getId() == id) {
				System.out.printf("Patient ID: %d | Name: %s | Total Bill: %.2f \n", p.getId(), p.getName(), p.payDetails());
				System.out.println("Patient " + p.getId() + " found!");
				found = true;
				break;
			} 
			
			if(found) {
				System.out.println("Patient not found! ");
				found = false;
			}
		}
	}catch(IllegalArgumentException e) {
		System.out.println("Error: " + e.getMessage());
	}
	}
	
	public static void removePatient() {
		System.out.println("==== Remove Patient ====");
			
			if(patients.isEmpty()){
				System.out.println("No Patient has been added yet!");
			}
			
		try {
			int id = readPositiveInteger("Enter Patient ID to remove");
			boolean removed = false;
			Iterator<Patient> iterator = patients.iterator();
			while(iterator.hasNext()) {
				Patient p = iterator.next();
				
				if(p.getId() == id) {
					iterator.remove();
					System.out.println("Patient " + id + " has been removed!");
					removed = true;
					break;
				}
			}
		} catch(IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
	
	//add a checker to avoid duplicate IDs
	public static int avoidDupli(int id) {
		
		for(Patient p : patients) {
			if(p.getId() == id) {
				System.out.println("Existing ID!");
				System.out.println("Input another ID: ");
				id = sc.nextInt();
			}
		}
		return id;
	}
	
	
	
	public static void displayBills() {
		System.out.println();
		System.out.println("---- Bills Computation ----");
		
		if(patients.isEmpty()) {
			System.out.println("No Patient has been added yet");
			return;
		}	
		
		System.out.printf("%-20s %-20s %-15s%n", "Patient ID", "Name", "Total Bill");
		for(Patient p : patients) {
			System.out.printf("%-20d %-20s %-15f%n", p.getId(), p.getName(), p.payDetails());
			System.out.println();
		}
	}
}