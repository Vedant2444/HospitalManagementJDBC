package HospitalManagement;

import java.sql.*;
import java.util.Scanner;

public class patient {
	String url = "jdbc:mysql://localhost:3306/HospitalManagement?useSSL=false";
	String user = "root";
	String password = "root";
	
	public void register_user() {
		try {
			Connection con = 
					DriverManager.getConnection(url,user,password);
		
		Statement stat = con.createStatement();
		
		
		String query = "INSERT INTO patient VALUES(null,?,?,?,?,?,?)";
		
		PreparedStatement ps = 
					con.prepareStatement(query);
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter patient's first name: ");
		String f_name = sc.nextLine();
		System.out.print("Enter patient's last name: ");
		String l_name = sc.nextLine();
		System.out.print("Enter patient's age: ");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter patient's gender: ");
		String gender = sc.nextLine();
		System.out.print("Enter patient's mobile no.: ");
		long no = sc.nextLong();
		sc.nextLine();
		System.out.print("Enter patient's suspected disease: ");
		String disease = sc.nextLine();
		
		ps.setString(1, f_name);
		ps.setString(2, l_name);
		ps.setInt(3, age);
		ps.setString(4, gender);
		ps.setLong(5, no);
		ps.setString(6, disease);
		
		int rows = ps.executeUpdate();
		System.out.println(rows + "record inserted!");
		ps.close();
		stat.close();
		con.close();


		} catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	public void display_patients() {

	    try {
	        Connection con = DriverManager.getConnection(url, user, password);

	        Statement stat = con.createStatement();

	        ResultSet rs = stat.executeQuery("SELECT * FROM patient");

	        System.out.printf("%-12s %-15s %-15s %-8s %-10s %-15s %-20s%n",
	                "Patient ID", "First Name", "Last Name", "Age",
	                "Gender", "Mobile No", "Disease");

	        System.out.println("-------------------------------------------------------------------------------------------------");

	        while (rs.next()) {

	            System.out.printf("%-12d %-15s %-15s %-8d %-10s %-15d %-20s%n",
	                    rs.getInt("patient_id"),
	                    rs.getString("f_name"),
	                    rs.getString("l_name"),
	                    rs.getInt("age"),
	                    rs.getString("gender"),
	                    rs.getLong("phone_no"),
	                    rs.getString("disease"));
	        }

	        rs.close();
	        stat.close();
	        con.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public void search_patient() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			Statement stat = con.createStatement();
			
			String query = "SELECT * FROM patient WHERE patient_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter patient id to search: ");
			int pid = sc.nextInt();
			
			ps.setInt(1, pid);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				System.out.println("Patient found !");
				System.out.println("Patient Details: ");
				
				System.out.printf("%-12s %-15s %-15s %-8s %-10s %-20s%n",
		                "Patient ID", "First Name", "Last Name", "Age",
		                "Gender", "Disease");
				
				 System.out.println("------------------------------------------------------------------------------");
				 
				 System.out.printf("%-12d %-15s %-15s %-8d %-10s %-20s%n",
		                    rs.getInt("patient_id"),
		                    rs.getString("f_name"),
		                    rs.getString("l_name"),
		                    rs.getInt("age"),
		                    rs.getString("gender"),
		                    rs.getString("disease"));
				
				
			} else {
				System.out.println("Patient ID does not exists");
			}
			
			ps.close();
			rs.close();
			stat.close();
			con.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void update_patient() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM patient WHERE patient_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter patient id to update details: ");
			int pid = sc.nextInt();
			
			ps.setInt(1, pid);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				boolean toContinue = true;
				
					System.out.println();
					System.out.println("-----------------------------");
					System.out.println("Patient found !");
				while(toContinue) {
					System.out.println("-----------------------------");
					System.out.println("Select Detail to update: ");
					System.out.println("1.Update First Name");
					System.out.println("2.Update Last Name");
					System.out.println("3.Update Age");
					System.out.println("4.Update Mobile No.");
					System.out.println("5.Update disease");
					System.out.println("6.Exit");
					System.out.print("Choose an option: ");
				
					int ch = sc.nextInt();
					switch(ch) {
					case 1: String query1 = "UPDATE patient SET f_name = ? WHERE patient_id = ?";
							PreparedStatement ps1 = con.prepareStatement(query1);
							System.out.println("Update patient's first name: ");
							String fname = sc.nextLine();
					
							ps1.setString(1, fname);
							ps1.setInt(2, pid);
					
							int rows1 = ps1.executeUpdate();
					
							if(rows1 > 0) {
									System.out.println("Updated Successfully !");
							} else {
									System.out.println("No records updated");
							}
							ps1.close();
							break;
					case 2: String query2 = "UPDATE patient SET l_name = ? WHERE patient_id = ?";
							PreparedStatement ps2 = con.prepareStatement(query2);
							System.out.println("Update patient's last name: ");
							String lname = sc.nextLine();
							
							ps2.setString(1, lname);
							ps2.setInt(2, pid);
							
							int rows2 = ps2.executeUpdate();
							
							if(rows2 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps2.close();
							break;
					case 3: String query3 = "UPDATE patient SET age = ? WHERE patient_id = ?";
							PreparedStatement ps3 = con.prepareStatement(query3);
							System.out.print("Update patient's age: ");
							int age3 = sc.nextInt();
							
							ps3.setInt(1, age3);
							ps3.setInt(2, pid);
							
							int rows3 = ps3.executeUpdate();
							if(rows3 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps3.close();
							break;
					case 4: String query4 = "UPDATE patient SET phone_no = ? WHERE patient_id = ?";
							PreparedStatement ps4 = con.prepareStatement(query4);
							System.out.print("Update patient's mobile no: ");
							long pnum = sc.nextLong();
							
							ps4.setLong(1, pnum);
							ps4.setInt(2, pid);
							
							int rows4 = ps4.executeUpdate();
							if(rows4 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps4.close();
							break;
					case 5: String query5 = "UPDATE patient SET disease = ? WHERE patient_id = ?";
							PreparedStatement ps5 = con.prepareStatement(query5);
							System.out.println("Update patient's disease: ");
							String disease = sc.nextLine();
							
							ps5.setString(1, disease);
							ps5.setInt(2, pid);
							
							int rows5 = ps5.executeUpdate();
							if(rows5 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps5.close();
							break;
					case 6: toContinue = false;
							System.out.println("Returning to main menu");
							break;
					default : System.out.println("Invalid choice");
							
					}
				
				}
			} else {
				System.out.println("Patient id does not exists");
			}
			
			ps.close();
			rs.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void delete_patient() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "DELETE FROM patient WHERE patient_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter patient id to delete records: ");
			int pid = sc.nextInt();
			
			ps.setInt(1, pid);
			
			int rows = ps.executeUpdate();
			if(rows > 0) {
				System.out.println("Patient record deleted successfully");
			} else {
				System.out.println("No records deleted");
			}
			sc.close();
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
	



	

	
	

