package com.pravin.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pravin.entity.Employee;
import com.pravin.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee APIs", description = "Operations related to Employee Management")
public class EmployeeController {

	@Autowired
	private EmployeeService service;

	// ================= CREATE =================

	@Operation(summary = "Create a new employee", description = "Adds a new employee record. Email must be unique.")
	@PostMapping
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee emp) {
		return ResponseEntity.ok(service.addNewEmployee(emp));
	}

	@Operation(summary = "Bulk insert employees", description = "Adds multiple employees in a single request with duplicate email validation")
	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> addAllEmployee(@RequestBody List<Employee> empList) {
		return ResponseEntity.ok(service.addAll(empList));
	}

	// ================= UPDATE =================

	@Operation(summary = "Update employee salary", description = "Updates salary of an employee using employee ID")
	@PatchMapping("/{id}/salary")
	public ResponseEntity<Employee> updateSalary(
			@Parameter(description = "Employee ID", example = "101") @PathVariable Long id,

			@Parameter(description = "New salary", example = "55000") @RequestParam Double salary) {

		return ResponseEntity.ok(service.updateSalary(id, salary));
	}

	@Operation(summary = "Update employee email", description = "Updates email of an employee ensuring uniqueness")
	@PatchMapping("/{id}/email")
	public ResponseEntity<Employee> updateEmail(@PathVariable Long id, @RequestParam String email) {

		return ResponseEntity.ok(service.updateEmpDetails(id, email));
	}

	// ================= READ =================

	@Operation(summary = "Get employee by ID", description = "Fetches employee details using employee ID")
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Long id) {
		return ResponseEntity.ok(service.findById(id).orElseThrow());
	}

	@Operation(summary = "Get all employees", description = "Fetches all employee records")
	@GetMapping
	public ResponseEntity<List<Employee>> findAll() {
		return ResponseEntity.ok(service.findAll());
	}

	// ================= DELETE =================

	@Operation(summary = "Delete employee by ID", description = "Deletes employee record using employee ID")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteById(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.ok("Employee deleted successfully");
	}

	// ================= FILTER / SEARCH =================

	@Operation(summary = "Employees joined after a date", description = "Fetch employees who joined after the given date")
	@GetMapping("/joined-after")
	public ResponseEntity<List<Employee>> findAfterJoiningDate(
			@Parameter(example = "2024-01-01") @RequestParam LocalDate date) {

		return ResponseEntity.ok(service.getEmployeesJoinedAfter(date));
	}

	@Operation(summary = "Employees with salary greater than value", description = "Fetch employees whose salary is greater than the given amount")
	@GetMapping("/salary-greater-than")
	public ResponseEntity<List<Employee>> salaryGreaterThan(@Parameter(example = "40000") @RequestParam Double salary) {

		return ResponseEntity.ok(service.getEmployeesWithSalaryGreaterThan(salary));
	}

	@Operation(summary = "Get active employees", description = "Fetch only active employees")
	@GetMapping("/active")
	public ResponseEntity<List<Employee>> getActiveEmployee() {
		return ResponseEntity.ok(service.getActiveEmployees());
	}

	@Operation(summary = "Search employees by name", description = "Search employees whose name contains the given keyword")
	@GetMapping("/search")
	public ResponseEntity<List<Employee>> searchByName(@Parameter(example = "ra") @RequestParam String keyword) {

		return ResponseEntity.ok(service.searchEmployeesByName(keyword));
	}

	// ================= PAGINATION =================

	@Operation(summary = "Get highest paid employees", description = "Fetch highest paid employees using pagination and sorting")
	@GetMapping("/highest-paid")
	public ResponseEntity<List<Employee>> getHighestPaidEmployees(Pageable pageable) {

		return ResponseEntity.ok(service.getHighestPaidEmployees(pageable));
	}
}
