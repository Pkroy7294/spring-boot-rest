package com.pravin.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pravin.entity.Employee;

@Repository
public interface EmployeeCrudRepository extends JpaRepository<Employee, Long> {
	
	@Query("SELECT e FROM Employee e WHERE e.dateOfJoining > :date")
	List<Employee> findEmployeesJoinedAfter(@Param("date") LocalDate date);
	
	@Query("SELECT e FROM Employee e WHERE e.salary > :salary")
	List<Employee> findEmployeesWithSalaryGreaterThan(@Param("salary") Double salary);
	
	@Query("SELECT e FROM Employee e WHERE e.active = true")
	List<Employee> findActiveEmployees();
	
	@Query("SELECT e FROM Employee e WHERE e.department = :dept")
	List<Employee> findEmployeesByDepartment(@Param("dept") String dept);
	
	@Query("SELECT e FROM Employee e WHERE e.name LIKE %:keyword%")
	List<Employee> findEmployeesByNameContaining(@Param("keyword") String keyword);

	@Query("SELECT e FROM Employee e ORDER BY e.salary DESC")
	List<Employee> findHighestPaidEmployees(Pageable pageable);
	
	Optional<Employee> findByEmail(String email);
	boolean existsByEmail(String email);



}
