package com.pravin.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.pravin.entity.Employee;

@Component
public interface EmployeeService {
	Employee addNewEmployee(Employee emp);

	List<Employee> addAll(List<Employee> empList);

	public Employee updateSalary(Long id, Double salary);

	Optional<Employee> findById(Long id);

	List<Employee> findAll();

	public Employee updateEmpDetails(Long id, String emailId);

	void deleteById(long id);

	List<Employee> getEmployeesJoinedAfter(LocalDate date);

	List<Employee> getEmployeesWithSalaryGreaterThan(Double salary);

	List<Employee> getActiveEmployees();

	List<Employee> getEmployeesByDepartment(String dept);

	List<Employee> searchEmployeesByName(String keyword);

	List<Employee> getHighestPaidEmployees(Pageable pageable);

}
