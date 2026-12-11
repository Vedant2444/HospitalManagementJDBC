package HospitalManagement;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class appointment {
	String url = "jdbc:mysql://localhost:3306/HospitalManagement?useSSL=false";
	String user = "root";
	String password = "root";
	
	
	public static LocalDate getValidDate() {
		DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.print("Enter appointment date (dd-MM-yyyy): ");
			String dateInput = sc.nextLine();
		
			try {
				LocalDate date = LocalDate.parse(dateInput, dateFormat);
				return date;
			} catch (DateTimeParseException e) {
				System.out.println("Invalid date format");
			}
		}
	}	
	
	public static LocalTime getValidTime() {
		DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.print("Enter appointment time (HH:mm): ");
			String timeInput = sc.nextLine();
		
			try {
				LocalTime time = LocalTime.parse(timeInput, timeFormat);
				return time;
			} catch (DateTimeParseException e) {
				System.out.println("Invalid time format");
			}
		}
	}
		
	
	public void book_appointment() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM appointment WHERE doctor_id = ? AND appointment_date = ? AND appointment_time = ? AND status = 'scheduled'";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			String query1 = "INSERT INTO appointment VALUES(null,?,?,?,?,DEFAULT)";
			
			PreparedStatement ps1 = con.prepareStatement(query1);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter patient_id: ");
			int pid = sc.nextInt();
			System.out.print("Enter doctor id: ");
			int d_id = sc.nextInt();
			LocalDate date = getValidDate();
			LocalTime time = getValidTime();
			
			ps.setInt(1, d_id);
			ps.setDate(2, java.sql.Date.valueOf(date));
			ps.setTime(3, java.sql.Time.valueOf(time));
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println("Sorry, that time slot is already scheduled. Please select other date or time.");
			} else {
				ps1.setInt(1,pid);
				ps1.setInt(2,d_id);
				ps1.setDate(3, java.sql.Date.valueOf(date));
				ps1.setTime(4, java.sql.Time.valueOf(time));
				
				int rows = ps1.executeUpdate();
				if(rows>0) {
					System.out.println("Appointment scheduled successfully!");
				} else {
					System.out.println("Check details and try again !");
				}
			}
			rs.close();
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void display_appointment() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT "
					+ "a.appointment_id,"
					+ "p.f_name AS patient_name,"
					+ "d.f_name AS doctor_name,"
					+ "d.specialization,"
					+ "a.appointment_date,"
					+ "a.appointment_time,"
					+ "a.status"
					+ " FROM appointment a INNER JOIN patient p ON a.patient_id = p.patient_id"
					+ " INNER JOIN doctor d ON a.doctor_id = d.doctor_id;";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			ResultSet rs = ps.executeQuery();
			
			System.out.printf("%-18s %-15s %-15s %-15s %-18s %-18s %-12s%n",
	                "Appointment ID", "Patient Name", "Doctor Name", "Specialization",
	                 "Appointment Date","Appointment Time", "status");
		 
		    System.out.println("---------------------------------------------------------------------------------------------------------------");
			while(rs.next()) {
				System.out.printf("%-18d %-15s %-15s %-15s %-18s %-18s %-12s%n",
			 			rs.getInt("appointment_id"),
			 			rs.getString("patient_name"),
			 			rs.getString("doctor_name"),
			 			rs.getString("specialization"),
			 			rs.getDate("appointment_date"),
			 			rs.getTime("appointment_time"),
			 			rs.getString("status"));
			 			
			}
			rs.close();
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void search_appointment() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			
			boolean toContinue = true;
			Scanner sc = new Scanner(System.in);
			
			while(toContinue) {
				System.out.println();
				System.out.println("-------------------------------------------------------------------------------------------------");
				System.out.println("Select an option to search: ");
				System.out.println("1.Search by appointment id");
				System.out.println("2.Search by patient id");
				System.out.println("3.Search by doctor id");
				System.out.println("4.Exit");
				System.out.print("Enter a choice: ");
				int ch = sc.nextInt();
				
				switch(ch) {
				case 1: String query1 = "SELECT "
				        + "a.appointment_id, "
				        + "p.f_name AS patient_name, "
				        + "d.f_name AS doctor_name, "
				        + "d.specialization, "
				        + "a.appointment_date, "
				        + "a.appointment_time, "
				        + "a.status "
				        + "FROM appointment a "
				        + "INNER JOIN patient p ON a.patient_id = p.patient_id "
				        + "INNER JOIN doctor d ON a.doctor_id = d.doctor_id "
				        + "WHERE a.appointment_id = ?";
				
						PreparedStatement ps1 = con.prepareStatement(query1);
						System.out.print("Enter appointment id: ");
						int a_id = sc.nextInt();
						ps1.setInt(1, a_id);
						
						ResultSet rs1 = ps1.executeQuery();
							System.out.printf("%-18s %-15s %-15s %-15s %-18s %-18s %-12s%n",
					                "Appointment ID", "Patient Name", "Doctor Name", "Specialization",
					                 "Appointment Date","Appointment Time", "status");
						 
						    System.out.println("---------------------------------------------------------------------------------------------------------------");
							while(rs1.next()) {
								System.out.printf("%-18d %-15s %-15s %-15s %-18s %-18s %-12s%n",
							 			rs1.getInt("appointment_id"),
							 			rs1.getString("patient_name"),
							 			rs1.getString("doctor_name"),
							 			rs1.getString("specialization"),
							 			rs1.getDate("appointment_date"),
							 			rs1.getTime("appointment_time"),
							 			rs1.getString("status"));
								
							}
							rs1.close();
							ps1.close();
							break;
				case 2: String query2 = "SELECT "
				        + "a.appointment_id, "
				        + "p.f_name AS patient_name, "
				        + "d.f_name AS doctor_name, "
				        + "d.specialization, "
				        + "a.appointment_date, "
				        + "a.appointment_time, "
				        + "a.status "
				        + "FROM appointment a "
				        + "INNER JOIN patient p ON a.patient_id = p.patient_id "
				        + "INNER JOIN doctor d ON a.doctor_id = d.doctor_id "
				        + "WHERE a.patient_id = ?";
					PreparedStatement ps2 = con.prepareStatement(query2);
					System.out.print("Enter patient id: ");
					int p_id = sc.nextInt();
					ps2.setInt(1, p_id);
				
				ResultSet rs2 = ps2.executeQuery();
					System.out.printf("%-18s %-15s %-15s %-15s %-18s %-18s %-12s%n",
			                "Appointment ID", "Patient Name", "Doctor Name", "Specialization",
			                 "Appointment Date","Appointment Time", "status");
				 
				    System.out.println("---------------------------------------------------------------------------------------------------------------");
					while(rs2.next()) {
						System.out.printf("%-18d %-15s %-15s %-15s %-18s %-18s %-12s%n",
					 			rs2.getInt("appointment_id"),
					 			rs2.getString("patient_name"),
					 			rs2.getString("doctor_name"),
					 			rs2.getString("specialization"),
					 			rs2.getDate("appointment_date"),
					 			rs2.getTime("appointment_time"),
					 			rs2.getString("status"));
						
							}
							rs2.close();
							ps2.close();	
							break;
				case 3: String query3 = "SELECT "
				        + "a.appointment_id, "
				        + "p.f_name AS patient_name, "
				        + "d.f_name AS doctor_name, "
				        + "d.specialization, "
				        + "a.appointment_date, "
				        + "a.appointment_time, "
				        + "a.status "
				        + "FROM appointment a "
				        + "INNER JOIN patient p ON a.patient_id = p.patient_id "
				        + "INNER JOIN doctor d ON a.doctor_id = d.doctor_id "
				        + "WHERE a.doctor_id = ?";
				PreparedStatement ps3 = con.prepareStatement(query3);
				System.out.print("Enter doctor id: ");
				int d_id = sc.nextInt();
				ps3.setInt(1, d_id);
				
				ResultSet rs3 = ps3.executeQuery();
					System.out.printf("%-18s %-15s %-15s %-15s %-18s %-18s %-12s%n",
			                "Appointment ID", "Patient Name", "Doctor Name", "Specialization",
			                 "Appointment Date","Appointment Time", "status");
				 
				    System.out.println("---------------------------------------------------------------------------------------------------------------");
					while(rs3.next()) {
						System.out.printf("%-18d %-15s %-15s %-15s %-18s %-18s %-12s%n",
					 			rs3.getInt("appointment_id"),
					 			rs3.getString("patient_name"),
					 			rs3.getString("doctor_name"),
					 			rs3.getString("specialization"),
					 			rs3.getDate("appointment_date"),
					 			rs3.getTime("appointment_time"),
					 			rs3.getString("status"));
						
							} 
							rs3.close();
							ps3.close();	
							break;
				case 4: toContinue = false;
						System.out.println("Returning to main menu.");
						break;
				default: System.out.println("Invalid Choice");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	public void update_appointment_details(){
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM appointment WHERE appointment_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter appointment id to update: ");
			int apid = sc.nextInt();
			
			ps.setInt(1, apid);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				boolean toContinue = true;
				System.out.println("Appointment details found !");
				while(toContinue) {
					System.out.println("-----------------------------------");
					System.out.println("Select detail to update");
					System.out.println("1.Change Doctor");
					System.out.println("2.Update Appointment date");
					System.out.println("3.Update Appointment time");
					System.out.println("4.Update status");
					System.out.println("5.Exit");
					System.out.print("Enter choice: ");
					int ch = sc.nextInt();
					
					switch(ch) {
					case 1: String query1 = "UPDATE appointment SET doctor_id = ? WHERE appointment_id = ?";
							PreparedStatement ps1 = con.prepareStatement(query1);
							System.out.print("Enter new doctor id: ");
							int did = sc.nextInt();
					
							ps1.setInt(1, did);
							ps1.setInt(2,apid);
					
							int rows1 = ps1.executeUpdate();
							if(rows1 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps1.close();
							break;
					case 2: String query2 = "UPDATE appointment SET appointment_date = ? WHERE appointment_id = ?";
							PreparedStatement ps2 = con.prepareStatement(query2);
							LocalDate date = getValidDate();
					
							ps2.setDate(1, java.sql.Date.valueOf(date));
							ps2.setInt(2, apid);
					
							int rows2 = ps2.executeUpdate();
							if(rows2 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps2.close();
							break;
							
					case 3: String query3 = "UPDATE appointment SET appointment_time = ? WHERE appointment_id = ?";
							PreparedStatement ps3 = con.prepareStatement(query3);
							LocalTime time = getValidTime();
					
							ps3.setTime(1, java.sql.Time.valueOf(time));
							ps3.setInt(2, apid);
					
							int rows3 = ps3.executeUpdate();
							if(rows3 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps3.close();
							break;
					case 4: String query4 = "UPDATE appointment SET status = ? WHERE appointment_id = ?";
							PreparedStatement ps4 = con.prepareStatement(query4);
							System.out.println("Enter appointment status: ");
							String status = sc.nextLine();
					
							ps4.setString(1,status);
							ps4.setInt(2, apid);
					
							int rows4 = ps4.executeUpdate();
							if(rows4 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps4.close();
							break;
					case 5: toContinue = false;
							System.out.println("Returning to main menu");
						}
					
				
				}
			} else {
				System.out.println("No appointment record found.");
			}
			ps.close();
			con.close();

		} catch(SQLException e) {
			e.printStackTrace();	
		}
	}
	
	public void cancel_appointment() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "UPDATE appointment SET status = 'cancelled' WHERE appointment_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter appointment id to cancel appointment: ");
			int apid = sc.nextInt();
			
			ps.setInt(1, apid);
			int rows1 = ps.executeUpdate();
			if(rows1 > 0) {
				System.out.println("Appointment cancelled successfully !");
			} else {
				System.out.println("No records updated");
			}
			ps.close();
			
			
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
