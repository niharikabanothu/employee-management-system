package com.niharika.ems.repository;

import com.niharika.ems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    // Find all employees in a department
    List<Employee> findByDepartmentId(Long departmentId);

    // Find employees with salary greater than given amount (JOIN query)
    @Query("SELECT e FROM Employee e JOIN e.department d WHERE e.salary > :salary")
    List<Employee> findEmployeesWithSalaryGreaterThan(@Param("salary") Double salary);

    // Find employees by department name using JOIN
    @Query("SELECT e FROM Employee e JOIN e.department d WHERE d.name = :deptName")
    List<Employee> findByDepartmentName(@Param("deptName") String deptName);

    // Find employees assigned to a specific project
    @Query("SELECT e FROM Employee e JOIN e.projects p WHERE p.id = :projectId")
    List<Employee> findByProjectId(@Param("projectId") Long projectId);

    // Count employees in each department
    @Query("SELECT d.name, COUNT(e) FROM Employee e JOIN e.department d GROUP BY d.name")
    List<Object[]> countEmployeesByDepartment();

    // Find employees by designation
    List<Employee> findByDesignationIgnoreCase(String designation);
}
