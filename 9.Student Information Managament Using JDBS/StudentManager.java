import java.sql.*;
import java.util.Scanner;


public class StudentManager {
    static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    static final String USER = "system";
    static final String PASS = "1212"; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection conn = null;

        try {
            
            System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Connected successfully!");

            while (true) {
                System.out.println("\n--- Student Database Menu ---");
                System.out.println("1. Add Student (Create)");
                System.out.println("2. View All Students (Read)");
                System.out.println("3. Update Student CGPA (Update)");
                System.out.println("4. Delete Student (Delete)");
                System.out.println("5. Exit");
                System.out.print("Choice: ");
                int choice = sc.nextInt();

                if (choice == 5) break;

                switch (choice) {
                    case 1:
                        conn.setAutoCommit(false); 
                        try {
                            String sql = "INSERT INTO Student (rollno, name, dept, cgpa) VALUES (?, ?, ?, ?)";
                            PreparedStatement pstmt = conn.prepareStatement(sql);
                            
                            System.out.print("Enter Roll No: ");
                            pstmt.setInt(1, sc.nextInt());
                            sc.nextLine(); 
                            System.out.print("Enter Name: ");
                            pstmt.setString(2, sc.nextLine());
                            System.out.print("Enter Department: ");
                            pstmt.setString(3, sc.nextLine());
                            System.out.print("Enter CGPA: ");
                            pstmt.setDouble(4, sc.nextDouble());

                            pstmt.executeUpdate();
                            conn.commit(); 
                            System.out.println("Record added successfully!");
                        } catch (SQLException e) {
                            conn.rollback(); 
                            System.err.println("Transaction rolled back: " + e.getMessage());
                        }
                        break;

                    case 2: 
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
                        System.out.println("\nRollNo | Name | Dept | CGPA");
                        System.out.println("---------------------------");
                        while (rs.next()) {
                            System.out.printf("%-7d | %-10s | %-10s | %.2f\n", 
                                rs.getInt("rollno"), rs.getString("name"), 
                                rs.getString("dept"), rs.getDouble("cgpa"));
                        }
                        break;

                    case 3:
                        conn.setAutoCommit(false);
                        try {
                            System.out.print("Enter Roll No to update: ");
                            int rno = sc.nextInt();
                            System.out.print("Enter new CGPA: ");
                            double newCgpa = sc.nextDouble();

                            String updateSql = "UPDATE Student SET cgpa = ? WHERE rollno = ?";
                            PreparedStatement upstmt = conn.prepareStatement(updateSql);
                            upstmt.setDouble(1, newCgpa);
                            upstmt.setInt(2, rno);

                            int rows = upstmt.executeUpdate();
                            if (rows > 0) {
                                conn.commit();
                                System.out.println("Update successful!");
                            } else {
                                System.out.println("Record not found.");
                            }
                        } catch (SQLException e) {
                            conn.rollback();
                            System.err.println("Update failed: " + e.getMessage());
                        }
                        break;

                    case 4: 
                        System.out.print("Enter Roll No to delete: ");
                        int delRno = sc.nextInt();
                        String delSql = "DELETE FROM Student WHERE rollno = ?";
                        PreparedStatement dpstmt = conn.prepareStatement(delSql);
                        dpstmt.setInt(1, delRno);
                        int dRows = dpstmt.executeUpdate();
                        if (dRows > 0) System.out.println("Record deleted.");
                        else System.out.println("Record not found.");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            }
        } catch (SQLException e) {
            System.err.println("JDBC Error: " + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
                sc.close();
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
    }
}