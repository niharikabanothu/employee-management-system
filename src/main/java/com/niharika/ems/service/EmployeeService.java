package com.niharika.ems.service;

import com.niharika.ems.exception.ResourceNotFoundException;
import com.niharika.ems.model.Department;
import com.niharika.ems.model.Employee;
import com.niharika.ems.model.Project;
import com.niharika.ems.repository.DepartmentRepository;
import com.niharika.ems.repository.EmployeeRepository;
import com.niharika.ems.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private ProjectRepository projectRepository;

    // Create employee
    public Employee createEmployee(Employee employee, Long departmentId) {
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new IllegalArgumentException("Employee with email '" + employee.getEmail() + "' already exists");
        }
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department", "id", departmentId));
        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));
    }

    // Update employee
    public Employee updateEmployee(Long id, Employee employeeDetails, Long departmentId) {
        Employee employee = getEmployeeById(id);
        employee.setName(employeeDetails.getName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setSalary(employeeDetails.getSalary());
        employee.setDesignation(employeeDetails.getDesignation());
        if (departmentId != null) {
            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new ResourceNotFoundException("Department", "id", departmentId));
            employee.setDepartment(department);
        }
        return employeeRepository.save(employee);
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }

    // Get employees by department
    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department", "id", departmentId));
        return employeeRepository.findByDepartmentId(departmentId);
    }

    // Get employees with salary > given amount
    public List<Employee> getEmployeesWithSalaryGreaterThan(Double salary) {
        return employeeRepository.findEmployeesWithSalaryGreaterThan(salary);
    }

    // Assign employee to project
    public Employee assignToProject(Long employeeId, Long projectId) {
        Employee employee = getEmployeeById(employeeId);
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", projectId));
        List<Project> projects = employee.getProjects();
        if (!projects.contains(project)) {
            projects.add(project);
            employee.setProjects(projects);
        }
        return employeeRepository.save(employee);
    }

    // Remove employee from project
    public Employee removeFromProject(Long employeeId, Long projectId) {
        Employee employee = getEmployeeById(employeeId);
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", projectId));
        employee.getProjects().remove(project);
        return employeeRepository.save(employee);
    }

    // Get department-wise employee count
    public Map<String, Long> getDepartmentWiseCount() {
        List<Object[]> results = employeeRepository.countEmployeesByDepartment();
        Map<String, Long> countMap = new HashMap<>();
        for (Object[] row : results) {
            countMap.put((String) row[0], (Long) row[1]);
        }
        return countMap;
    }

    // Get employees by department name
    public List<Employee> getEmployeesByDepartmentName(String deptName) {
        return employeeRepository.findByDepartmentName(deptName);
    }
}
