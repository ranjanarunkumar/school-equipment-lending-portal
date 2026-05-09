package com.school.service;

import com.school.model.LendingRecord;
import com.school.repository.LendingRecordRepository;
import com.school.model.Equipment;
import com.school.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LendingRecordService {

    @Autowired
    private LendingRecordRepository lendingRecordRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    public LendingRecord borrowEquipment(Long equipmentId, Long userId, String notes) throws SQLException {
        // Validate inputs
        if (equipmentId == null || equipmentId <= 0) {
            throw new IllegalArgumentException("Invalid equipment ID");
        }
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        Equipment equipment = equipmentRepository.findById(equipmentId);
        if (equipment == null) {
            throw new IllegalArgumentException("Equipment not found");
        }

        if (equipment.getAvailableQuantity() <= 0) {
            throw new IllegalArgumentException("Equipment is not available for borrowing");
        }

        // Create lending record
        LendingRecord record = new LendingRecord();
        record.setEquipmentId(equipmentId);
        record.setUserId(userId);
        record.setStatus("active");
        record.setNotes(notes != null ? notes : "");

        // Decrease available quantity
        equipment.setAvailableQuantity(equipment.getAvailableQuantity() - 1);
        equipmentRepository.update(equipmentId, equipment);

        return lendingRecordRepository.save(record);
    }

    public LendingRecord returnEquipment(Long recordId) throws SQLException {
        if (recordId == null || recordId <= 0) {
            throw new IllegalArgumentException("Invalid lending record ID");
        }

        LendingRecord record = lendingRecordRepository.findById(recordId);
        if (record == null) {
            throw new IllegalArgumentException("Lending record not found");
        }

        if ("returned".equals(record.getStatus())) {
            throw new IllegalArgumentException("Equipment already returned");
        }

        // Update return date and status
        lendingRecordRepository.updateReturnDate(recordId, LocalDateTime.now());

        // Increase available quantity
        Equipment equipment = equipmentRepository.findById(record.getEquipmentId());
        if (equipment != null) {
            equipment.setAvailableQuantity(equipment.getAvailableQuantity() + 1);
            equipmentRepository.update(record.getEquipmentId(), equipment);
        }

        return lendingRecordRepository.findById(recordId);
    }

    public List<LendingRecord> getUserLendingRecords(Long userId) throws SQLException {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        return lendingRecordRepository.findByUserId(userId);
    }

    public List<LendingRecord> getAllLendingRecords() throws SQLException {
        return lendingRecordRepository.findAll();
    }
}