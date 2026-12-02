package com.devsuperior.aulalazy.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.devsuperior.aulalazy.entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	@Query("SELECT obj FROM Employee obj JOIN FETCH obj.department") //usar a clausula JOIN FETCH (para evitar problema N+1 queries) na query JPQL para mostrar a JPA que deve ir ao banco de dados somente 1x
	List<Employee> findEmployeesWithDepartments();
}
