package com.niharika.ems.controller;

import com.niharika.ems.dto.ApiResponse;
import com.niharika.ems.model.Employee;
import com.niharika.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // POST /api/employees?departmentId=1 — Create employee
    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@Valid @RequestBody Employee employee,
                                                                 @RequestParam Long departmentId) {
        Employee created = employeeService.createEmployee(employee, departmentId);
        return new ResponseEntity<>(ApiResponse.success("Employee created successfully", created), HttpStatus.CREATED);
    }

    // GET /api/employees — Get all employees
    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(ApiResponse.success("Employees fetched successfully", employees));
    }

    // GET /api/employees/{id} — Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(ApiResponse.success("Employee fetched successfully", employee));
    }

    // PUT /api/employees/{id}?departmentId=2 — Update employee
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> updateEmployee(@PathVariable Long id,
                                                                 @Valid @RequestBody Employee employee,
                                                                 @RequestParam(required = false) Long departmentId) {
        Employee updated = employeeService.updateEmployee(id, employee, departmentId);
        return ResponseEntity.ok(ApiResponse.success("Employee updated successfully", updated));
    }

    // DELETE /api/employees/{id} — Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee deleted successfully", null));
    }

    // GET /api/employees/department/{departmentId} — Get by department
    @GetMapping("/department/{departmentId}")
    public ResponseEntity<ApiResponse<List<Employee>>> getByDepartment(@PathVariable Long departmentId) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(departmentId);
        return ResponseEntity.ok(ApiResponse.success("Employees fetched by department", employees));
    }

    // GET /api/employees/salary?min=50000 — Get employees with salary > min
    @GetMapping("/salary")
    public ResponseEntity<ApiResponse<List<Employee>>> getBySalary(@RequestParam Double min) {
        List<Employee> employees = employeeService.getEmployeesWithSalaryGreaterThan(min);
        return ResponseEntity.ok(ApiResponse.success("Employees with salary > " + min, employees));
    }

    // POST /api/employees/{empId}/projects/{projectId} — Assign to project
    @PostMapping("/{empId}/projects/{projectId}")
    public ResponseEntity<ApiResponse<Employee>> assignToProject(@PathVariable Long empId,
                                                                  @PathVariable Long projectId) {
        Employee employee = employeeService.assignToProject(empId, projectId);
        return ResponseEntity.ok(ApiResponse.success("Employee assigned to project", employee));
    }

    // DELETE /api/employees/{empId}/projects/{projectId} — Remove from project
    @DeleteMapping("/{empId}/projects/{projectId}")
    public ResponseEntity<ApiResponse<Employee>> removeFromProject(@PathVariable Long empId,
                                                                    @PathVariable Long projectId) {
        Employee employee = employeeService.removeFromProject(empId, projectId);
        return ResponseEntity.ok(ApiResponse.success("Employee removed from project", employee));
    }

    // GET /api/employees/stats/department-count — Department wise count
    @GetMapping("/stats/department-count")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getDeptWiseCount() {
        Map<String, Long> countMap = employeeService.getDepartmentWiseCount();
        return ResponseEntity.ok(ApiResponse.success("Department-wise employee count", countMap));
    }
}
