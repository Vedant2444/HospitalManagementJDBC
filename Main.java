package HospitalManagement;

import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner(System.in);
	public static void patientmanagement() {
		patient p = new patient();
		boolean toPatient = true;
		while(toPatient) {
			System.out.println();
			System.out.println("-----------------MANAGE PATIENT--------------");
			System.out.println("1.Register Patient");
			System.out.println("2.Display Paients");
			System.out.println("3.Search Patient");
			System.out.println("4.Update Patient");
			System.out.println("5.Delete Patient");
			System.out.println("6.Exit");
			System.out.print("Enter choice: ");
			int ch1 = sc.nextInt();
			
			switch(ch1) {
			case 1: p.register_user();
					break;
			case 2: p.display_patients();
					break;
			case 3: p.search_patient();
					break;
			case 4: p.update_patient();
					break;
			case 5: p.delete_patient();
					break;
			case 6: toPatient = false;
					break;
			default: System.out.println("Invalid Choice");
			}
			
		}
		
	}
	
	public static void doctormanagement() {
		doctor d = new doctor();
		boolean toDoctor = true;
		while(toDoctor) {
			System.out.println();
			System.out.println("-----------------MANAGE DOCTORS--------------");
			System.out.println("1.Register Doctor");
			System.out.println("2.Display Doctors");
			System.out.println("3.Search Doctor");
			System.out.println("4.Update Doctor records");
			System.out.println("5.Delete Doctor records");
			System.out.println("6.Search doctors by specialization");
			System.out.println("7.Exit");
			System.out.print("Enter choice: ");
			int ch2 = sc.nextInt();
			
			switch(ch2) {
			case 1: d.register_doctor();
					break;
			case 2: d.display_doctors();
					break;
			case 3: d.search_doctor();
					break;
			case 4: d.update_doctor();
					break;
			case 5: d.delete_doctorrecords();
					break;
			case 6: d.searchbyspec();
					break;
			case 7: toDoctor = false;
					break;
			default: System.out.println("Invalid Choice");
			}
		}
	}
	
	public static void appointment_management() {
		appointment ap = new appointment();
		boolean toAppointment = true;
		while(toAppointment) {
			System.out.println();
			System.out.println("-----------------MANAGE APPOINTMENTS--------------");
			System.out.println("1.Book Appointment");
			System.out.println("2.Display Appointments");
			System.out.println("3.Search Appointments");
			System.out.println("4.Update Appointment Details");
			System.out.println("5.Cancel Appontment");
			System.out.println("6.Exit");
			System.out.print("Enter choice: ");
			int ch2 = sc.nextInt();
			
			switch(ch2) {
				case 1: ap.book_appointment();
						break;
				case 2: ap.display_appointment();
						break;
				case 3: ap.search_appointment();
						break;
				case 4: ap.update_appointment_details();
						break;
				case 5: ap.cancel_appointment();
						break;
				case 6: toAppointment = false;
						break;
				default: System.out.println("Invalid Choice");
				}
			}
	}
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		boolean toloop = true;
		
		while(toloop) {
			System.out.println();
			System.out.println("-----------------HOSPITAL MANAGEMENT SYSTEM--------------");
			System.out.println("1.Patient Management");
			System.out.println("2.Doctor Management");
			System.out.println("3.Appointment Management");
			System.out.println("4.Exit");
			System.out.print("Enter choice: ");
			int ch = sc.nextInt();
			
			switch(ch) {
			case 1: patientmanagement();
					break;
			case 2: doctormanagement();
					break;
			case 3: appointment_management();
					break;
			case 4: toloop = false;
					break;
			default: System.out.println("Invalid Choice");
			}
			
		}
		
		
		//p.register_user();
		//p.display_patients();
		//p.search_patient();
		//p.update_patient();
		//p.delete_patient();
		//d.register_doctor();
		//d.display_doctors();
		//d.search_doctor();
		//d.update_doctor();
		//d.delete_doctorrecords();
		//d.searchbyspec();
		//ap.book_appointment();
		//ap.display_appointment();
		//ap.search_appointment();
		//ap.update_appointment_details();
		//ap.cancel_appointment();
		sc.close();
	}

}
