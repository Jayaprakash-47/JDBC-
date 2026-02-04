package org.example;
import java.sql.*;
import JDBC.EmployeeDAO;
import JDBC.DBConnection;

public class Main {
    public static void main(String[] args) {

       /* try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM employee")) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " " +
                                rs.getString(2)
                );
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }*/

        EmployeeDAO dao = new EmployeeDAO();

        System.out.println("---- INSERT ----");
        dao.insertEmployee(102, "Alex");

        System.out.println("---- SELECT ----");
        dao.getAllEmployees();

        System.out.println("---- UPDATE ----");
        dao.updateEmployee(102, "Alexander");

        System.out.println("---- SELECT AFTER UPDATE ----");
        dao.getAllEmployees();

        System.out.println("---- DELETE ----");
        dao.deleteEmployee(102);

        System.out.println("---- FINAL SELECT ----");
        dao.getAllEmployees();
    }
}

