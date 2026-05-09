package com.school.repository;

import com.school.model.LendingRecord;
import com.school.database.DatabaseConnection;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class LendingRecordRepository {

    public LendingRecord save(LendingRecord record) throws SQLException {
        String query = "INSERT INTO lending_records (equipment_id, user_id, status, notes) VALUES (?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        pstmt.setLong(1, record.getEquipmentId());
        pstmt.setLong(2, record.getUserId());
        pstmt.setString(3, record.getStatus() != null ? record.getStatus() : "active");
        pstmt.setString(4, record.getNotes());

        pstmt.executeUpdate();

        ResultSet generatedKeys = pstmt.getGeneratedKeys();
        if (generatedKeys.next()) {
            record.setId(generatedKeys.getLong(1));
        }

        generatedKeys.close();
        pstmt.close();
        return record;
    }

    public List<LendingRecord> findByUserId(Long userId) throws SQLException {
        List<LendingRecord> records = new ArrayList<>();
        String query = "SELECT lr.*, e.name as equipment_name, u.username FROM lending_records lr " +
                "JOIN equipment e ON lr.equipment_id = e.id " +
                "JOIN users u ON lr.user_id = u.id WHERE lr.user_id = ? ORDER BY lr.lend_date DESC";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setLong(1, userId);
        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            records.add(mapRowToRecord(rs));
        }

        rs.close();
        pstmt.close();
        return records;
    }

    public List<LendingRecord> findAll() throws SQLException {
        List<LendingRecord> records = new ArrayList<>();
        String query = "SELECT lr.*, e.name as equipment_name, u.username FROM lending_records lr " +
                "JOIN equipment e ON lr.equipment_id = e.id " +
                "JOIN users u ON lr.user_id = u.id ORDER BY lr.lend_date DESC";

        Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            records.add(mapRowToRecord(rs));
        }

        rs.close();
        stmt.close();
        return records;
    }

    public LendingRecord findById(Long id) throws SQLException {
        String query = "SELECT lr.*, e.name as equipment_name, u.username FROM lending_records lr " +
                "JOIN equipment e ON lr.equipment_id = e.id " +
                "JOIN users u ON lr.user_id = u.id WHERE lr.id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setLong(1, id);
        ResultSet rs = pstmt.executeQuery();

        LendingRecord record = null;
        if (rs.next()) {
            record = mapRowToRecord(rs);
        }

        rs.close();
        pstmt.close();
        return record;
    }

    public void updateReturnDate(Long id, java.time.LocalDateTime returnDate) throws SQLException {
        String query = "UPDATE lending_records SET return_date = ?, status = 'returned' WHERE id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setTimestamp(1, java.sql.Timestamp.valueOf(returnDate));
        pstmt.setLong(2, id);
        pstmt.executeUpdate();
        pstmt.close();
    }

    private LendingRecord mapRowToRecord(ResultSet rs) throws SQLException {
        LendingRecord record = new LendingRecord();
        record.setId(rs.getLong("id"));
        record.setEquipmentId(rs.getLong("equipment_id"));
        record.setUserId(rs.getLong("user_id"));
        record.setEquipmentName(rs.getString("equipment_name"));
        record.setUsername(rs.getString("username"));
        record.setLendDate(rs.getTimestamp("lend_date").toLocalDateTime());
        Timestamp returnDate = rs.getTimestamp("return_date");
        if (returnDate != null) {
            record.setReturnDate(returnDate.toLocalDateTime());
        }
        record.setStatus(rs.getString("status"));
        record.setNotes(rs.getString("notes"));
        return record;
    }
}