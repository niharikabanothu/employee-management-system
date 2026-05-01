package com.niharika.ems.service;

import com.niharika.ems.dto.AttendanceReportDTO;
import com.niharika.ems.exception.ResourceNotFoundException;
import com.niharika.ems.model.Attendance;
import com.niharika.ems.model.Employee;
import com.niharika.ems.repository.AttendanceRepository;
import com.niharika.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // Mark attendance
    public Attendance markAttendance(Long employeeId, LocalDate date, Attendance.AttendanceStatus status) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", employeeId));
        Attendance attendance = new Attendance(employee, date, status);
        return attendanceRepository.save(attendance);
    }

    // Get all attendance for an employee
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", employeeId));
        return attendanceRepository.findByEmployeeId(employeeId);
    }

    // Get attendance between dates
    public List<Attendance> getAttendanceBetweenDates(Long employeeId, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, startDate, endDate);
    }

    // Get attendance report / summary
    public AttendanceReportDTO getAttendanceReport(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", employeeId));
        List<Object[]> results = attendanceRepository.getAttendanceSummary(employeeId);
        Map<String, Long> summary = new HashMap<>();
        for (Object[] row : results) {
            summary.put(row[0].toString(), (Long) row[1]);
        }
        return new AttendanceReportDTO(employeeId, employee.getName(), summary);
    }

    // Count present days in a month
    public Long getPresentDaysInMonth(Long employeeId, int month, int year) {
        return attendanceRepository.countPresentDays(employeeId, month, year);
    }

    // Update attendance
    public Attendance updateAttendance(Long attendanceId, Attendance.AttendanceStatus status) {
        Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance", "id", attendanceId));
        attendance.setStatus(status);
        return attendanceRepository.save(attendance);
    }
}
