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
			case 7: editPatient();
					break;
			case 8: System.out.println("Exiting Program");
					break;
			default:System.out.println("Invalid Input! Input 1 - 5 Only!");
					break;
			}
			
		}while(choice != 8);
		
	}
	
	public static void displayMenu() {
		System.out.println("1: Add In Patient");
		System.out.println("2: Add Out Patient");
		System.out.println("3: Add Emergency Patient");
		System.out.println("4: Display all Bills");
		System.out.println("5: Search Patient ID");
		System.out.println("6: Remove Patient");
		System.out.println("7: Edit Patient Details");
		System.out.println("8: Exit program");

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
		}catch(IllegalArgumentException e ) {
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
		}catch(InvalidChargeException e) {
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
	        while (true) {
	            boolean duplicate = false;
	            for (Patient p : patients) {
	                if (p.getId() == id) {
	                    duplicate = true;
	                    break;
	                }
	            }
	            if (!duplicate) {
	                return id;
	            }
	            System.out.println("ID already exists! Please enter a different ID:");
	            id = sc.nextInt();
	            sc.nextLine();
	        }
	    }
	
	public static void editPatient() {
			System.out.println("==== Edit Patient Details ====");
			if(patients.isEmpty()) {
				System.out.println("No Patient has been added yet.");
				return;
			}
			try {
				System.out.println("Enter Patient ID: ");
				int id = sc.nextInt();
				
				boolean found = false;
				
				Patient patientToEdit = null;
				for(Patient p : patients) {
					if(p.getId() == id) {
						patientToEdit = p;
						System.out.println("==== Current Details of Patient " + id + " ====");
						System.out.printf("%-20s %-20s %-25s\n", "Patient ID", "Name", "Consultation Fee");
						System.out.printf("%-20d %-20s %-25f\n", p.getId(), p.getName(), p.getConsFee());
						found = true;
					} 
				}
				
				if(!found){
					System.out.println("Patient ID not found! Cannot edit Details");
				}
				
				if(patientToEdit instanceof InPatient) {
					InPatient ip = (InPatient) patientToEdit;
					System.out.printf("Days: %d\nRoom Rate: %.2f\nMedicine: %.2f\n", ip.getDays(), ip.getRate(), ip.getMedicine());
				}else if(patientToEdit instanceof OutPatient) {
					OutPatient op = (OutPatient) patientToEdit;
					System.out.printf("Laboratory Fee: %.2f\nMedicine: %.2f\n", op.getLabFee(), op.getMedicine());
				}else if(patientToEdit instanceof EmergencyPatient) {
					EmergencyPatient ep = (EmergencyPatient) patientToEdit;
					System.out.printf("Emergency Fee: %.2f\nMedicine Fee: %.2f\n", ep.getEmergencyFee(), ep.getMedicine());
				}
				
				int choice;
				do {
					System.out.println("What would you like to edit? ");
					System.out.print("1: Name\n 2: Consultation Fee");
					
					if(patientToEdit instanceof InPatient) {
						System.out.println("3: Days\n 4: Rate\n 5: Medicine");
					} else if(patientToEdit instanceof OutPatient) {
						System.out.print("3: Laboratory Fee\n 4: Medicine\n");
					} else if(patientToEdit instanceof EmergencyPatient) {
						System.out.print("3: Emergency Fee\n4: Medicine\n");
					}
					
					System.out.println("0: Finish Editing");
					System.out.println("Enter your choice: ");
					choice = sc.nextInt();
					
					try {
						switch(choice) {
						case 1: System.out.println("Enter new name: ");
								String newName = sc.nextLine();
								patientToEdit.setName(newName);
								System.out.println("Name has been changed to " + patientToEdit.getName());
								break;
						case 2: System.out.println("Enter new Consultation Fee: ");
								double newConsFee = sc.nextDouble();
								patientToEdit.setConsF(newConsFee);
								System.out.println("Consultation Fee has been changed!");
								break;
						case 3: if(patientToEdit instanceof InPatient) {
									System.out.println("Enter Days: ");
									int newDays = sc.nextInt();
									((InPatient) patientToEdit).setDays(newDays);
									System.out.println("Days Updated!");
								}else if (patientToEdit instanceof OutPatient) {
									System.out.println("Enter new Laboratory Fee: ");
									// add a checker if ever the user entered the same amount as before
									double newLabF = sc.nextDouble();
									((OutPatient)patientToEdit).setLabFee(newLabF);
									System.out.println("Laboratory Fee has been changed!");
								}else if(patientToEdit instanceof EmergencyPatient) {
									System.out.println("Enter new Emergency Fee: ");
									double newEmergencyFee = sc.nextDouble();
									((EmergencyPatient) patientToEdit).setEmergencyFee(newEmergencyFee);
									System.out.println("New Emergency Fee has been set!");
									
								}break;
						case 4: if(patientToEdit instanceof InPatient) {
									System.out.println("Enter new rate: ");
									double newRate = sc.nextDouble();
									((InPatient) patientToEdit).setRate(newRate);
									System.out.println("Rate successfully updated!");
						}		else if(patientToEdit instanceof OutPatient) {
									System.out.println("Enter new Medicine Fee: ");
									double newMedicine = sc.nextDouble();
									((OutPatient) patientToEdit).setMedicine(newMedicine);
									System.out.println("Medicine Fee has been changed!");
						}		else if(patientToEdit instanceof EmergencyPatient) {
						}			System.out.println("Enter new Medicine Fee: ");
									double newMedicine = sc.nextDouble();
									((OutPatient) patientToEdit).setMedicine(newMedicine);
									System.out.println("Medicine Fee has been changed!");
									break;
						case 5: System.out.println("Enter new Medicine Fee: ");
								double nMedicine = sc.nextDouble();
								((InPatient) patientToEdit).setMedicine(nMedicine);
								System.out.println("Medicine Fee has been changed!");
								break;
						case 0: break;
						}		
						
					}catch(IllegalArgumentException e) {
						System.out.println("Error: " + e.getMessage());
					}
				
				}while(choice != 0);
				
				}catch(IllegalArgumentException e) {
				System.out.println("Error: " + e.getMessage());
				}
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