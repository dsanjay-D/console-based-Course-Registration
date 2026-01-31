package courseregpkg;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CourseRegProject {

	static Scanner sc = new Scanner(System.in);
	static Connection con = null;

	// ================= MAIN =================
	public static void main(String[] args) throws Exception {

		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/j2eetest", "root", "root");

		while (true) {
			System.out.println("\n1. Manager");
			System.out.println("2. Faculty");
			System.out.println("3. Student");
			System.out.println("4. Exit");
			System.out.print("Enter choice : ");

			int ch = sc.nextInt();
			sc.nextLine();

			if (ch == 1) {

				// ==================MANAGER LOGIN ==================
				adminLogin();
				boolean b = true;
				while (b) {
					// =============MANAGER MENU=====================
					System.out.println("\n--- Manager Menu ---");
					System.out.println("");
					System.out.println("1.Insert Faculty");
					System.out.println("2.Remove Faculty");
					System.out.println("3.Update Faculty");
					System.out.println("4.Fetch All Faculty");
					System.out.println("5.Fetch One Faculty");
					System.out.println("6.Back");
					System.out.print("Enter choice : ");

					int c = sc.nextInt();
					sc.nextLine();

					if (c == 1)
						insertFaculty();
					else if (c == 2)
						removeFaculty();
					else if (c == 3)
						updateFaculty();
					else if (c == 4)
						fetchAllFaculty();
					else if (c == 5)
						fetchOneFaculty();
					else if (c == 6)
						break;
					else
						System.out.println("Invalid choice!");
				}

			} 
			else if (ch == 2) {
				// ====================FACULTY LOGIN=====================
				System.out.println("1.faculty registration (if new member) \n2.faculty login \n3.back");
				int op = sc.nextInt();
				if (op == 1) {
					insertFaculty();
				} else if (op == 2) {
					facultyLogin();
					boolean s = true;
					while (s) {

						// ===================FACULTY MENU====================
						System.out.println("\n--- Faculty Menu ---");
						System.out.println("");
						System.out.println("1.Update Faculty");
						System.out.println("2.Fetch All Students");
						System.out.println("3.Fetch One Student");
						System.out.println("4.Back");
						System.out.print("Enter choice : ");

						int c = sc.nextInt();
						sc.nextLine();

						if (c == 1)
							updateFaculty();
						else if (c == 2)
							fetchAllStudents();
						else if (c == 3)
							fetchOneStudent();
						else if (c == 4)
							break;
						else
							System.out.println("Invalid choice!");
					}

				} else if (op == 3) {
					break;
				}
			}

			else if (ch == 3) {

				System.out.println("1.student registration (if new) \n2.student login \n3.exit");
				int op = sc.nextInt();
				if (op == 1) {
					insertstudents();
				} else if (op == 2) {
					studentLogin();
					boolean s = true;
					while (s) {
						System.out.println("\n--- Student Menu ---");
						System.out.println("");
						System.out.println("1.Fetch My Details");
						System.out.println("2.update student");
						System.out.println("3.Back");
						System.out.print("Enter choice : ");
						System.out.println("");
						System.out.println("-----------------------------------------------");
						System.out.println("");

						int c = sc.nextInt();
						sc.nextLine();

						if (c == 1) {
							fetchMyDetails();
						}
						else if(c == 2) {
							 updatestudents();
						}
						else if (c == 3)
							break;
						else
							System.out.println("Invalid choice!");
					}

				} else if (op == 3) {
					break;
				}

			}

			else if (ch == 4)
				break;
		}
	}

	// ================= ADMIN LOGIN =================
	public static boolean adminLogin() throws SQLException {

		final String an = "admin@gmail.com";
		final String ap = "admin123";

		System.out.print("Enter admin mail : ");
		String m = sc.nextLine();
		System.out.print("Enter admin password : ");
		String p = sc.nextLine();
		System.out.println("login successful");

		if (an.equals(m) && ap.equals(p))
			return true;

		System.out.println("Invalid credentials, try again");
		System.out.print("Enter admin mail : ");
		m = sc.nextLine();
		System.out.print("Enter admin password : ");
		p = sc.nextLine();

		return an.equals(m) && ap.equals(p);
	}

	// ================= FACULTY LOGIN =================
	public static boolean facultyLogin() throws SQLException {

		System.out.print("Enter faculty mail : ");
		String m = sc.nextLine();
		System.out.print("Enter faculty password : ");
		String p = sc.nextLine();

		PreparedStatement ps = con.prepareStatement("SELECT * FROM faculty WHERE mail=? AND password=?");
		ps.setString(1, m);
		ps.setString(2, p);

		ResultSet rs = ps.executeQuery();
		if (rs.next())
			return true;

		System.out.println("Invalid credentials, try again");
		System.out.print("Enter faculty mail : ");
		m = sc.nextLine();
		System.out.print("Enter faculty password : ");
		p = sc.nextLine();

		ps.setString(1, m);
		ps.setString(2, p);
		rs = ps.executeQuery();

		return rs.next();
	}

	// ================= STUDENT LOGIN =================
	public static boolean studentLogin() throws SQLException {

		System.out.print("Enter student mail : ");
		String m = sc.nextLine();
		System.out.print("Enter student password : ");
		String p = sc.nextLine();

		PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE mail=? AND password=?");
		ps.setString(1, m);
		ps.setString(2, p);

		ResultSet rs = ps.executeQuery();
		if (rs.next())
			return true;

		System.out.println("Invalid credentials, try again");
		System.out.print("Enter student mail : ");
		m = sc.nextLine();
		System.out.print("Enter student password : ");
		p = sc.nextLine();

		ps.setString(1, m);
		ps.setString(2, p);
		rs = ps.executeQuery();

		return rs.next();
	}

	
	
	// =================MANAGER METHODS==================
	public static void insertFaculty() throws SQLException {

	    System.out.print("Sno : ");
	    int sno = sc.nextInt();
	    sc.nextLine();

	    System.out.print("Name : ");
	    String name = sc.nextLine();

	    System.out.print("Subject : ");
	    String sub = sc.nextLine();

	    System.out.print("Salary : ");
	    double sal = sc.nextDouble();
	    sc.nextLine();

	    System.out.print("Mobile : ");
	    String mob = sc.nextLine();

	    System.out.print("Mail : ");
	    String mail = sc.nextLine();

	    System.out.print("Password : ");
	    String pass = sc.nextLine();

	    PreparedStatement ps = con.prepareStatement(
	        "INSERT INTO faculty(sno, name, subject, sal, mobile, mail, password) VALUES (?,?,?,?,?,?,?)"
	    );

	    ps.setInt(1, sno);
	    ps.setString(2, name);
	    ps.setString(3, sub);
	    ps.setDouble(4, sal);
	    ps.setString(5, mob);
	    ps.setString(6, mail);
	    ps.setString(7, pass);

	    ps.executeUpdate();
	    System.out.println("Faculty inserted successfully");
	}

	public static void removeFaculty() throws SQLException {
	       System.out.print("Enter faculty mail : ");
	        String mail = sc.nextLine();

	        PreparedStatement ps =
	                con.prepareStatement("DELETE FROM faculty WHERE mail=?");
	        ps.setString(1, mail);
	        ps.executeUpdate();

	        System.out.println("Faculty removed");
	}

	public static void updateFaculty() throws SQLException {
		 System.out.print("Enter faculty mail (to update) : ");
	        String mail = sc.nextLine();

	        System.out.print("Enter new name : ");
	        String name = sc.nextLine();

	        System.out.print("Enter new subject : ");
	        String subject = sc.nextLine();

	        System.out.print("Enter new salary : ");
	        double sal = sc.nextDouble();
	        sc.nextLine(); // clear buffer

	        System.out.print("Enter new mobile : ");
	        String mobile = sc.nextLine();

	        System.out.print("Enter new password : ");
	        String password = sc.nextLine();

	        PreparedStatement ps = con.prepareStatement(
	            "UPDATE faculty SET name=?, subject=?, sal=?, mobile=?, password=? WHERE mail=?"
	        );

	        ps.setString(1, name);
	        ps.setString(2, subject);
	        ps.setDouble(3, sal);
	        ps.setString(4, mobile);
	        ps.setString(5, password);
	        ps.setString(6, mail);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Faculty details updated successfully ✅");
	        } else {
	            System.out.println("No faculty found with this mail ❌");
	        }
	}

	public static void fetchAllFaculty() throws SQLException {
		  ResultSet rs = con.createStatement().executeQuery("SELECT * FROM faculty");
	        while (rs.next()) {
	            System.out.println(
	                    rs.getInt("sno") + " | "  +
	                    rs.getString("name") + " | " +
	                    rs.getString("subject") + " | " +
	                    rs.getDouble("sal")+ " | " +
	                    rs.getString("mail")+ " | " +
	                    rs.getString("password"));
	        }
	}

	public static void fetchOneFaculty() throws SQLException {
		 System.out.print("Enter faculty mail : ");
	        String mail = sc.nextLine();

	        PreparedStatement ps =
	                con.prepareStatement("SELECT * FROM faculty WHERE mail=?");
	        ps.setString(1, mail);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            System.out.println(
	                    rs.getString("name") + " " +
	                    rs.getString("subject"));
	        }
	}

	public static void fetchAllStudents() throws SQLException {
		 ResultSet rs = con.createStatement().executeQuery("SELECT * FROM student");
	        while (rs.next()) {
	            System.out.println(
	                    rs.getInt("sno") + " " +
	                    rs.getString("name"));
	        }
	}

	public static void fetchOneStudent() throws SQLException {
		 System.out.print("Enter student mail : ");
	        String mail = sc.nextLine();

	        PreparedStatement ps =
	                con.prepareStatement("SELECT * FROM student WHERE mail=?");
	        ps.setString(1, mail);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            System.out.println(
	                    rs.getString("name") + " " +
	                    rs.getString("course"));
	        }
	}
	
	public static void fetchMyDetails() throws SQLException {
		 System.out.print("Enter your mail : ");
	        String mail = sc.nextLine();

	        PreparedStatement ps =
	                con.prepareStatement("SELECT * FROM student WHERE mail=?");
	        ps.setString(1, mail);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            System.out.println(
	                    rs.getString("name") + " " +
	                    rs.getString("course") + " " +
	                    rs.getDouble("fees"));
	        }
	}
	
	public static void insertstudents() throws SQLException {

	    System.out.print("Sno : ");
	    int sno = sc.nextInt();
	    sc.nextLine();

	    System.out.print("Name : ");
	    String name = sc.nextLine();

	    System.out.print("course : ");
	    String course = sc.nextLine();
	    
	    System.out.print("trainer : ");
	    String trainer = sc.nextLine();

	    System.out.print("fees : ");
	    double fees = sc.nextDouble();
	    sc.nextLine();
	    
	    System.out.print("Mail : ");
	    String mail = sc.nextLine();

	    System.out.print("Password : ");
	    String password = sc.nextLine();

	    System.out.print("Mobile : ");
	    String contact = sc.nextLine();


	    PreparedStatement ps = con.prepareStatement(
	        "INSERT INTO student(sno, name, course,trainer, fees, mail, password,contact) VALUES (?,?,?,?,?,?,?,?)"
	    );

	    ps.setInt(1, sno);
	    ps.setString(2, name);
	    ps.setString(3, course);
	    ps.setString(4, trainer);
	    ps.setDouble(5, fees);
	    ps.setString(6, mail);
	    ps.setString(7, password);
	    ps.setString(8, contact);

	    ps.executeUpdate();
	    System.out.println("Faculty inserted successfully");
	}
	
	public static void removestudent() throws SQLException {
	       System.out.print("Enter serial number : ");
	        String sno = sc.nextLine();

	        PreparedStatement ps =
	                con.prepareStatement("DELETE FROM student WHERE sno=?");
	        ps.setString(1, sno);
	        ps.executeUpdate();

	        System.out.println("Student removed");
	}
	
	public static void updatestudents() throws SQLException {
		
		 	System.out.print("Enter student sno (to update) : ");
	        String sno = sc.nextLine();

	        System.out.print("Enter new name : ");
	        String name = sc.nextLine();

	        System.out.print("Enter new course : ");
	        String course = sc.nextLine();
	        
	        System.out.print("Enter new course : ");
	        String trainer = sc.nextLine();

	        System.out.print("Enter new mail : ");
	        String mail = sc.nextLine();

	        System.out.print("Enter new password : ");
	        String password = sc.nextLine();

	        PreparedStatement ps = con.prepareStatement(
	            "UPDATE faculty SET name=?, course=?, trainer=?, mail=?, password=? WHERE sno=?"
	        );

	        ps.setString(1, name);
	        ps.setString(2, course);
	        ps.setString(3, trainer);
	        ps.setString(4, mail);
	        ps.setString(5, password);
	        ps.setString(6, sno);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Students details updated successfully ✅");
	        } else {
	            System.out.println("No student found with this serial no"+sno);
	        }
	}
	
}
