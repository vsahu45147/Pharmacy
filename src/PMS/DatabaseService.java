package PMS;

import java.sql.*;

public class DatabaseService {
    private Connection connection;

    public DatabaseService() {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pharmacy", "username", "password");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addMedicine(Medicine medicine) {
        String sql = "INSERT INTO medicines (name, manufacturer, quantity, price) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, medicine.getName());
            pstmt.setString(2, medicine.getManufacturer());
            pstmt.setInt(3, medicine.getQuantity());
            pstmt.setDouble(4, medicine.getPrice());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMedicine(Medicine medicine) {
        String sql = "UPDATE medicines SET name = ?, manufacturer = ?, quantity = ?, price = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, medicine.getName());
            pstmt.setString(2, medicine.getManufacturer());
            pstmt.setInt(3, medicine.getQuantity());
            pstmt.setDouble(4, medicine.getPrice());
            pstmt.setInt(5, medicine.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteMedicine(int id) {
        String sql = "DELETE FROM medicines WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllMedicines() {
        String sql = "SELECT * FROM medicines";
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pharmacy", "root", "viswa@123klr");
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        try {
            Statement stmt = connection.createStatement();
            return stmt.executeQuery(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
