package com.niharika.ems.repository;

import com.niharika.ems.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByEmployeeId(Long employeeId);

    List<Attendance> findByEmployeeIdAndDateBetween(Long employeeId, LocalDate startDate, LocalDate endDate);

    // Count present days for an employee in a month
    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.employee.id = :empId AND a.status = 'PRESENT' AND MONTH(a.date) = :month AND YEAR(a.date) = :year")
    Long countPresentDays(@Param("empId") Long empId, @Param("month") int month, @Param("year") int year);

    // Get attendance summary for an employee
    @Query("SELECT a.status, COUNT(a) FROM Attendance a WHERE a.employee.id = :empId GROUP BY a.status")
    List<Object[]> getAttendanceSummary(@Param("empId") Long empId);
}
