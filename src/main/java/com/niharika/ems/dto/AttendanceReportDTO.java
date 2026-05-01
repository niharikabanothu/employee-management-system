package com.niharika.ems.dto;

import java.util.Map;

public class AttendanceReportDTO {

    private Long employeeId;
    private String employeeName;
    private Map<String, Long> summary;
    private Long totalDays;

    public AttendanceReportDTO(Long employeeId, String employeeName, Map<String, Long> summary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.summary = summary;
        this.totalDays = summary.values().stream().mapToLong(Long::longValue).sum();
    }

    public Long getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public Map<String, Long> getSummary() { return summary; }
    public Long getTotalDays() { return totalDays; }
}
