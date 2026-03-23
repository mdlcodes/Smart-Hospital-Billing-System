package hios;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	private static ArrayList<Patient> patients = new ArrayList<>();
	private static Scanner sc = new Scanner(System.in);
	
	public static void main(String args[]) {
		int choice;
		
		do {
				displayMenu();
				choice = readInt("Enter choice: ");
				switch(choice) {
				case 1: addInPatient();
						break;
				case 2: addOutPatient();
						break;
				case 3: addEmerPatient();
						break;
				case 4: displayAllBills();
						break;
				case 5: System.out.println("Exiting program...");
				}
				default: System.out.println("Invalid Input");
		}
		while(choice != 5)
		
	}
	
	public void displayMenu() {
		System.out.println("---Choose your type of patient---");
		System.out.println("1: In Patient");
		System.out.println("2: Out Patient");
		System.out.println("3: Emergency Patient");
		System.out.println("4: Display Bills");
		System.out.println("5: Exit Program");

	}
	
	//		
	public int readInt(String prompt) {
		while(true) {
			try{
				System.out.println(prompt);
				int value = sc.nextInt();
				sc.nextLine();
				return value;
			}catch(InputMismatchException ime) {
				System.err.println("Invalid input! Integer only");
			}
		}
		 
	}
	
	public double readDouble(String prompt) {
		while(true) {
			try {
				System.out.println(prompt);
				double value = sc.nextDouble();
				sc.nextLine();
				return value;
			}catch(InputMismatchException ime) {
				System.err.println("Invalid input! Input a decimal only!");
			}
		}
	}
	
	public int readPositiveInt(String prompt) throws IllegalArgumentException{
		int value = readInt(prompt);
		if(value <= 0) {
			throw new IllegalArgumentException("Value must be positive");
		}
		return value;
	}
	
	public double readPositiveDouble(String prompt) throws IllegalArgumentException {
		double value = readDouble(prompt);
		if(value <= 0) {
			throw new IllegalArgumentException("Value must be positive!");
		}
		return value;
	}
	
	public void addInPatient() {
		System.out.println("------Add In Patient-------");
		int id = readInt("Enter Patient ID: ");
		System.out.println("Enter name: ");
		String name = sc.nextLine();
		double consF = readDouble("Enter Consultation Fee: ");
		int days = readInt("For how many days: ");
		double rate = readDouble("Enter rate: ");
		
	}
	
	public void addOutPatient() {}
	
	public void addEmerPatient() {}
	
	public void displayAllBills() {}
}
