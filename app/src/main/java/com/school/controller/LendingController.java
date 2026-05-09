package com.school.controller;

import com.school.model.LendingRecord;
import com.school.service.LendingRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/lending")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class LendingController {

    @Autowired
    private LendingRecordService lendingRecordService;

    @PostMapping("/borrow")
    public ResponseEntity<?> borrowEquipment(@RequestBody Map<String, Object> request) {
        try {
            if (request.get("equipmentId") == null || request.get("userId") == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ErrorResponse("Equipment ID and User ID are required"));
            }

            Long equipmentId = Long.parseLong(request.get("equipmentId").toString());
            Long userId = Long.parseLong(request.get("userId").toString());
            String notes = (String) request.get("notes");

            LendingRecord record = lendingRecordService.borrowEquipment(equipmentId, userId, notes);
            return ResponseEntity.status(HttpStatus.CREATED).body(record);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Database error"));
        }
    }

    @PostMapping("/return/{id}")
    public ResponseEntity<?> returnEquipment(@PathVariable Long id) {
        try {
            LendingRecord record = lendingRecordService.returnEquipment(id);
            return ResponseEntity.ok(record);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Database error"));
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserLendingRecords(@PathVariable Long userId) {
        try {
            List<LendingRecord> records = lendingRecordService.getUserLendingRecords(userId);
            return ResponseEntity.ok(records);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Database error"));
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllLendingRecords() {
        try {
            List<LendingRecord> records = lendingRecordService.getAllLendingRecords();
            return ResponseEntity.ok(records);
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Database error"));
        }
    }

    private static class ErrorResponse {
        public String error;

        ErrorResponse(String error) {
            this.error = error;
        }
    }
}