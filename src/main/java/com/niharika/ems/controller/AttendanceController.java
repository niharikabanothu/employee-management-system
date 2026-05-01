package com.niharika.ems.controller;

import com.niharika.ems.dto.ApiResponse;
import com.niharika.ems.dto.AttendanceReportDTO;
import com.niharika.ems.model.Attendance;
import com.niharika.ems.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    // POST /api/attendance?employeeId=1&date=2026-05-01&status=PRESENT
    @PostMapping
    public ResponseEntity<ApiResponse<Attendance>> markAttendance(@RequestParam Long employeeId,
                                                                   @RequestParam LocalDate date,
                                                                   @RequestParam Attendance.AttendanceStatus status) {
        Attendance attendance = attendanceService.markAttendance(employeeId, date, status);
        return new ResponseEntity<>(ApiResponse.success("Attendance marked successfully", attendance), HttpStatus.CREATED);
    }

    // GET /api/attendance/employee/{employeeId}
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<ApiResponse<List<Attendance>>> getByEmployee(@PathVariable Long employeeId) {
        List<Attendance> list = attendanceService.getAttendanceByEmployee(employeeId);
        return ResponseEntity.ok(ApiResponse.success("Attendance fetched successfully", list));
    }

    // GET /api/attendance/employee/{employeeId}/range?start=2026-04-01&end=2026-04-30
    @GetMapping("/employee/{employeeId}/range")
    public ResponseEntity<ApiResponse<List<Attendance>>> getByDateRange(@PathVariable Long employeeId,
                                                                         @RequestParam LocalDate start,
                                                                         @RequestParam LocalDate end) {
        List<Attendance> list = attendanceService.getAttendanceBetweenDates(employeeId, start, end);
        return ResponseEntity.ok(ApiResponse.success("Attendance fetched for date range", list));
    }

    // GET /api/attendance/employee/{employeeId}/report
    @GetMapping("/employee/{employeeId}/report")
    public ResponseEntity<ApiResponse<AttendanceReportDTO>> getReport(@PathVariable Long employeeId) {
        AttendanceReportDTO report = attendanceService.getAttendanceReport(employeeId);
        return ResponseEntity.ok(ApiResponse.success("Attendance report generated", report));
    }

    // GET /api/attendance/employee/{employeeId}/present-days?month=5&year=2026
    @GetMapping("/employee/{employeeId}/present-days")
    public ResponseEntity<ApiResponse<Long>> getPresentDays(@PathVariable Long employeeId,
                                                             @RequestParam int month,
                                                             @RequestParam int year) {
        Long count = attendanceService.getPresentDaysInMonth(employeeId, month, year);
        return ResponseEntity.ok(ApiResponse.success("Present days count for month " + month + "/" + year, count));
    }

    // PATCH /api/attendance/{id}?status=ABSENT
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Attendance>> updateAttendance(@PathVariable Long id,
                                                                     @RequestParam Attendance.AttendanceStatus status) {
        Attendance updated = attendanceService.updateAttendance(id, status);
        return ResponseEntity.ok(ApiResponse.success("Attendance updated successfully", updated));
    }
}
