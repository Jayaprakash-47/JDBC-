package JDBC;

import java.sql.*;

public class EmployeeDAO {

    // INSERT
    public void insertEmployee(int id, String name) {
        String sql = "INSERT INTO employee(id,name) VALUES(?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT
    public void getAllEmployees() {
        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateEmployee(int id, String newName) {
        String sql = "UPDATE employee SET name=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newName);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
