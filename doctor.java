package HospitalManagement;

import java.sql.*;
import java.util.Scanner;

public class doctor {
	String url = "jdbc:mysql://localhost:3306/HospitalManagement?useSSL=false";
	String user = "root";
	String password = "root";
	
	public void register_doctor() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "INSERT INTO doctor VALUES(null,?,?,?,?,?)";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Doctor's first name: ");
			String fname = sc.nextLine();
			System.out.println("Enter Doctor's last name: ");
			String lname = sc.nextLine();
			System.out.println("Enter Doctor's specialization: ");
			String spec = sc.nextLine();
			System.out.println("Enter Doctor's mobile no.: ");
			long num = sc.nextLong();
			System.out.print("Enter Doctor's fees: ");
			int fees = sc.nextInt();
			
			ps.setString(1, fname);
			ps.setString(2, lname);
			ps.setString(3, spec);
			ps.setLong(4, num);
			ps.setInt(5, fees);
			
			int rows = ps.executeUpdate();
			System.out.println(rows + " records updated!");
			
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void display_doctors() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			Statement stat = con.createStatement();
			
			ResultSet rs = stat.executeQuery("SELECT * FROM doctor");
			
			 System.out.printf("%-12s %-12s %-12s %-15s %-15s %-10s%n",
		                "Patient ID", "First Name", "Last Name", "Specialization",
		                 "Mobile No", "fees");
			 
			 System.out.println("--------------------------------------------------------------------------------------");
			 
			 while(rs.next()) {
				 
				 System.out.printf("%-12d %-12s %-12s %-15s %-15d %-10d%n",
						 			rs.getInt("doctor_id"),
						 			rs.getString("f_name"),
						 			rs.getString("l_name"),
						 			rs.getString("specialization"),
						 			rs.getLong("phone_no"),
						 			rs.getInt("fees"));
			 }
			 rs.close();
			 stat.close();
			 con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void search_doctor() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM doctor WHERE doctor_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter doctor id to search: ");
			int d_id = sc.nextInt();
			
			ps.setInt(1, d_id);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				System.out.println("Doctor details found ! ");
				
				System.out.printf("%-12s %-12s %-12s %-15s %-15s %-10s%n",
		                "Patient ID", "First Name", "Last Name", "Specialization",
		                 "Mobile No", "fees");
			 
			 System.out.println("--------------------------------------------------------------------------------------");
				
				System.out.printf("%-12d %-12s %-12s %-15s %-15d %-10d%n",
			 			rs.getInt("doctor_id"),
			 			rs.getString("f_name"),
			 			rs.getString("l_name"),
			 			rs.getString("specialization"),
			 			rs.getLong("phone_no"),
			 			rs.getInt("fees"));
			} else {
				System.out.println("No record exists");
			}
			
			rs.close();
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void update_doctor() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM doctor WHERE doctor_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter doctor id to update details: ");
			int d_id = sc.nextInt();
			
			ps.setInt(1, d_id);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				boolean toContinue = true;
				System.out.println("Doctor details found !");
				while(toContinue) {
					System.out.println("-----------------------------------");
					System.out.println("Select detail to update");
					System.out.println("1.Update First Name");
					System.out.println("2.Update Last Name");
					System.out.println("3.Update Specialization");
					System.out.println("4.Update mobile number");
					System.out.println("5.Update Fees");
					System.out.println("6.Exit");
					System.out.print("Enter choice: ");
					int ch = sc.nextInt();
					
					switch(ch) {
					case 1: String query1 = "UPDATE doctor SET f_name = ? WHERE doctor_id = ?";
							PreparedStatement ps1 = con.prepareStatement(query1);
							System.out.print("Enter new first name: ");
							String fname = sc.nextLine();
							
							ps1.setString(1, fname);
							ps1.setInt(2, d_id);
							
							int rows1 = ps1.executeUpdate();
							if(rows1 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps1.close();
							break;
					case 2: String query2 = "UPDATE doctor SET l_name = ? WHERE doctor_id = ?";
							PreparedStatement ps2 = con.prepareStatement(query2);
							System.out.print("Enter new last name: ");
							String lname = sc.nextLine();
							
							ps2.setString(1, lname);
							ps2.setInt(2, d_id);
							
							int rows2 = ps2.executeUpdate();
							if(rows2 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps2.close();
							break;
					case 3: String query3 = "UPDATE doctor SET specialization = ? WHERE doctor_id = ?";
							PreparedStatement ps3 = con.prepareStatement(query3);
							System.out.print("Enter new specialization: ");
							String spec = sc.nextLine();
							
							ps3.setString(1, spec);
							ps3.setInt(2, d_id);
							
							int rows3 = ps3.executeUpdate();
							if(rows3 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps3.close();
							break;
					case 4: String query4 = "UPDATE doctor SET phone_no = ? WHERE doctor_id = ?";
							PreparedStatement ps4 = con.prepareStatement(query4);
							System.out.print("Enter new mobile no: ");
							long num = sc.nextLong();
							
							ps4.setLong(1, num);
							ps4.setInt(2, d_id);
							
							int rows4 = ps4.executeUpdate();
							if(rows4 > 0) {
								System.out.println("Updated Successfully !");
							} else {
								System.out.println("No records updated");
							}
							ps4.close();
							break;
					case 5: String query5 = "UPDATE doctor SET fees = ? WHERE doctor_id = ?";
							PreparedStatement ps5 = con.prepareStatement(query5);
							System.out.print("Enter new fees: ");
							int fees = sc.nextInt();
							
							ps5.setInt(1, fees);
							ps5.setInt(2, d_id);
							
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
					default: System.out.println("Invalid choice");
					
					}
				}
			} else {
				System.out.println("No record exists!");
			}
			rs.close();
			ps.close();
			con.close();
				
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void delete_doctorrecords() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "DELETE FROM doctor WHERE doctor_id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter doctor id to delete: ");
			int d_id = sc.nextInt();
			
			ps.setInt(1, d_id);
			
			int rows = ps.executeUpdate();
			if(rows>0) {
				System.out.println("Record deleted successfully!");
			} else {
				System.out.println("No record found!");
			}
			
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	public void searchbyspec() {
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM doctor WHERE specialization LIKE ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter specialization: ");
			String spec = sc.nextLine();
			
			ps.setString(1, "%" + spec + "%");
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				System.out.println("Doctor records found for "+spec);
				
				System.out.printf("%-12s %-12s %-12s %-15s %-15s %-10s%n",
		                "Patient ID", "First Name", "Last Name", "Specialization",
		                 "Mobile No", "fees");
			 
			 System.out.println("--------------------------------------------------------------------------------------");
				
				System.out.printf("%-12d %-12s %-12s %-15s %-15d %-10d%n",
			 			rs.getInt("doctor_id"),
			 			rs.getString("f_name"),
			 			rs.getString("l_name"),
			 			rs.getString("specialization"),
			 			rs.getLong("phone_no"),
			 			rs.getInt("fees"));
			} else {
				System.out.println("No records found for "+ spec);
			}
			rs.close();
			ps.close();
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
