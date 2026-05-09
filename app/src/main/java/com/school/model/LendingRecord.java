package com.school.model;

import java.time.LocalDateTime;

public class LendingRecord {
    private Long id;
    private Long equipmentId;
    private Long userId;
    private String equipmentName;
    private String username;
    private LocalDateTime lendDate;
    private LocalDateTime returnDate;
    private String status; // active, returned
    private String notes;

    public LendingRecord() {}

    public LendingRecord(Long id, Long equipmentId, Long userId, LocalDateTime lendDate,
                         LocalDateTime returnDate, String status, String notes) {
        this.id = id;
        this.equipmentId = equipmentId;
        this.userId = userId;
        this.lendDate = lendDate;
        this.returnDate = returnDate;
        this.status = status;
        this.notes = notes;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getEquipmentName() { return equipmentName; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public LocalDateTime getLendDate() { return lendDate; }
    public void setLendDate(LocalDateTime lendDate) { this.lendDate = lendDate; }

    public LocalDateTime getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDateTime returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}