package com.school.repository;

import com.school.model.Equipment;
import com.school.database.DatabaseConnection;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EquipmentRepository {

    public List<Equipment> findAll() throws SQLException {
        List<Equipment> equipment = new ArrayList<>();
        String query = "SELECT * FROM equipment";

        Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            equipment.add(mapRowToEquipment(rs));
        }

        rs.close();
        stmt.close();
        return equipment;
    }

    public Equipment findById(Long id) throws SQLException {
        String query = "SELECT * FROM equipment WHERE id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setLong(1, id);
        ResultSet rs = pstmt.executeQuery();

        Equipment equipment = null;
        if (rs.next()) {
            equipment = mapRowToEquipment(rs);
        }

        rs.close();
        pstmt.close();
        return equipment;
    }

    public Equipment save(Equipment equipment) throws SQLException {
        String query = "INSERT INTO equipment (name, category, quantity, available_quantity, description) " +
                "VALUES (?, ?, ?, ?, ?)";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        pstmt.setString(1, equipment.getName());
        pstmt.setString(2, equipment.getCategory());
        pstmt.setInt(3, equipment.getQuantity());
        pstmt.setInt(4, equipment.getAvailableQuantity());
        pstmt.setString(5, equipment.getDescription());

        pstmt.executeUpdate();

        ResultSet generatedKeys = pstmt.getGeneratedKeys();
        if (generatedKeys.next()) {
            equipment.setId(generatedKeys.getLong(1));
        }

        generatedKeys.close();
        pstmt.close();
        return equipment;
    }

    public Equipment update(Long id, Equipment equipment) throws SQLException {
        String query = "UPDATE equipment SET name = ?, category = ?, quantity = ?, " +
                "available_quantity = ?, description = ? WHERE id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setString(1, equipment.getName());
        pstmt.setString(2, equipment.getCategory());
        pstmt.setInt(3, equipment.getQuantity());
        pstmt.setInt(4, equipment.getAvailableQuantity());
        pstmt.setString(5, equipment.getDescription());
        pstmt.setLong(6, id);

        pstmt.executeUpdate();
        pstmt.close();

        equipment.setId(id);
        return equipment;
    }

    public void deleteById(Long id) throws SQLException {
        String query = "DELETE FROM equipment WHERE id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setLong(1, id);
        pstmt.executeUpdate();
        pstmt.close();
    }

    private Equipment mapRowToEquipment(ResultSet rs) throws SQLException {
        Equipment equipment = new Equipment();
        equipment.setId(rs.getLong("id"));
        equipment.setName(rs.getString("name"));
        equipment.setCategory(rs.getString("category"));
        equipment.setQuantity(rs.getInt("quantity"));
        equipment.setAvailableQuantity(rs.getInt("available_quantity"));
        equipment.setDescription(rs.getString("description"));
        equipment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return equipment;
    }
}