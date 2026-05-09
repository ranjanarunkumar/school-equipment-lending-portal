package com.school.service;

import com.school.model.Equipment;
import com.school.repository.EquipmentRepository;
import com.school.util.ValidationUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.SQLException;
import java.util.List;

@Service
public class EquipmentService {

    @Autowired
    private EquipmentRepository equipmentRepository;

    public List<Equipment> getAllEquipment() throws SQLException {
        return equipmentRepository.findAll();
    }

    public Equipment getEquipmentById(Long id) throws SQLException {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid equipment ID");
        }
        return equipmentRepository.findById(id);
    }

    public Equipment addEquipment(Equipment equipment) throws SQLException {
        // Validate equipment data
        ValidationUtil.validateEquipment(
                equipment.getName(),
                equipment.getCategory(),
                equipment.getQuantity(),
                equipment.getAvailableQuantity(),
                equipment.getDescription()
        );

        return equipmentRepository.save(equipment);
    }

    public Equipment editEquipment(Long id, Equipment equipment) throws SQLException {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid equipment ID");
        }

        Equipment existing = equipmentRepository.findById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Equipment not found");
        }

        // Validate equipment data
        ValidationUtil.validateEquipment(
                equipment.getName(),
                equipment.getCategory(),
                equipment.getQuantity(),
                equipment.getAvailableQuantity(),
                equipment.getDescription()
        );

        return equipmentRepository.update(id, equipment);
    }

    public void deleteEquipment(Long id) throws SQLException {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid equipment ID");
        }

        Equipment existing = equipmentRepository.findById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Equipment not found");
        }

        equipmentRepository.deleteById(id);
    }
}