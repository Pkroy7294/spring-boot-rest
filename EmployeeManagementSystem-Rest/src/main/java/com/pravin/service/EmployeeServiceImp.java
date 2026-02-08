package com.pravin.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pravin.entity.Employee;
import com.pravin.exception.DuplicateEmailException;
import com.pravin.exception.EmployeeNotFoundException;
import com.pravin.repository.EmployeeCrudRepository;

@Service
public class EmployeeServiceImp implements EmployeeService {

	@Autowired
	private EmployeeCrudRepository repo;

	// ================= CREATE =================

	@Override
	public Employee addNewEmployee(Employee emp) {

		repo.findByEmail(emp.getEmail()).ifPresent(e -> {
			throw new DuplicateEmailException("Email already exists: " + emp.getEmail());
		});

		return repo.save(emp);
	}

	// ================= BULK INSERT =================

	@Transactional
	@Override
	public List<Employee> addAll(List<Employee> empList) {

		Set<String> emailSet = new HashSet<>();

		for (Employee emp : empList) {

			// duplicate email inside request
			if (!emailSet.add(emp.getEmail())) {
				throw new DuplicateEmailException("Duplicate email in request: " + emp.getEmail());
			}

			// duplicate email in DB
			if (repo.existsByEmail(emp.getEmail())) {
				throw new DuplicateEmailException("Email already exists in DB: " + emp.getEmail());
			}
		}

		return repo.saveAll(empList);
	}

	// ================= UPDATE =================

	@Override
	public Employee updateSalary(Long id, Double salary) {

		Employee emp = repo.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

		emp.setSalary(salary);
		return repo.save(emp);
	}

	@Override
	public Employee updateEmpDetails(Long id, String emailId) {

		Employee emp = repo.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

		Optional<Employee> existing = repo.findByEmail(emailId);

		if (existing.isPresent() && !existing.get().getId().equals(id)) {
			throw new DuplicateEmailException("Email already exists: " + emailId);
		}

		emp.setEmail(emailId);
		return repo.save(emp);
	}

	// ================= READ =================

	@Override
	public Optional<Employee> findById(Long id) {
		return repo.findById(id);
	}

	@Override
	public List<Employee> findAll() {
		return repo.findAll();
	}

	// ================= DELETE =================

	@Override
	public void deleteById(long id) {

		if (!repo.existsById(id)) {
			throw new EmployeeNotFoundException("Employee not found with id: " + id);
		}

		repo.deleteById(id);
	}

	// ================= ADVANCED QUERIES =================

	@Override
	public List<Employee> getEmployeesJoinedAfter(LocalDate date) {
		return repo.findEmployeesJoinedAfter(date);
	}

	@Override
	public List<Employee> getEmployeesWithSalaryGreaterThan(Double salary) {
		return repo.findEmployeesWithSalaryGreaterThan(salary);
	}

	@Override
	public List<Employee> getActiveEmployees() {
		return repo.findActiveEmployees();
	}

	@Override
	public List<Employee> getEmployeesByDepartment(String dept) {
		return repo.findEmployeesByDepartment(dept);
	}

	@Override
	public List<Employee> searchEmployeesByName(String keyword) {
		return repo.findEmployeesByNameContaining(keyword);
	}

	@Override
	public List<Employee> getHighestPaidEmployees(Pageable pageable) {
		return repo.findHighestPaidEmployees(pageable);
	}
}
